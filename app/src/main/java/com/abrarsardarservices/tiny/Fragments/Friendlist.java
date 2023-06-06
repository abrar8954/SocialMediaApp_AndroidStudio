package com.abrarsardarservices.tiny.Fragments;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.abrarsardarservices.tiny.Adapters.FriendlistAdapter;
import com.abrarsardarservices.tiny.Findfriends;
import com.abrarsardarservices.tiny.Models.UsersModel;
import com.abrarsardarservices.tiny.databinding.FragmentFriendlistBinding;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.firestore.DocumentChange;
import com.google.firebase.firestore.EventListener;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.FirebaseFirestoreException;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;

import static android.content.Context.MODE_PRIVATE;

//import com.firebase.ui.database.FirebaseRecyclerOptions;


public class Friendlist extends Fragment {
    FragmentFriendlistBinding binding;
    FirebaseDatabase database;
    FirebaseAuth auth;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentFriendlistBinding.inflate(inflater, container, false);
        View root = binding.getRoot();
        binding.addFriend.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                SharedPreferences preferences = getContext().getSharedPreferences("Selectsample", MODE_PRIVATE);
                SharedPreferences.Editor editor = preferences.edit();
                editor.putString("select", "A");
                editor.apply();

                Intent intent = new Intent(getContext(), Findfriends.class);
                intent.putExtra("select", "yes");
                startActivity(intent);
            }
        });

        ArrayList<UsersModel> list = new ArrayList<>();


        database = FirebaseDatabase.getInstance();
        auth = FirebaseAuth.getInstance();


        FriendlistAdapter adapter = new FriendlistAdapter(list, getContext());
        binding.recyclerVfriendL.setAdapter(adapter);

        LinearLayoutManager layoutManager = new LinearLayoutManager(getContext());
        binding.recyclerVfriendL.setLayoutManager(layoutManager);


//        database.getReference().child("Users").orderByChild("addFriend").equalTo("2").addValueEventListener(new ValueEventListener() {
//            @Override
//            public void onDataChange(@NonNull DataSnapshot snapshot) {
//                list.clear();
//                for (DataSnapshot dataSnapshot3 : snapshot.getChildren()) {
//                    UsersModel users = dataSnapshot3.getValue(UsersModel.class);
//                    users.setUserId(dataSnapshot3.getKey());
//
//                    SharedPreferences getshrd = getContext().getSharedPreferences("UserId", MODE_PRIVATE);
//                    String value = getshrd.getString("sendrequest", "show");
//                      list.add(users);
//                      binding.csAdd.setVisibility(View.GONE);
//                      binding.recyclerVfriendL.setVisibility(View.VISIBLE);
//
//
//                    DatabaseReference rootRef = FirebaseDatabase.getInstance().getReference().child("chats")
//                            .child(FirebaseAuth.getInstance().getUid() + users.getUserId());
//                    rootRef.addListenerForSingleValueEvent(new ValueEventListener() {
//                        @Override
//                        public void onDataChange(DataSnapshot snapshot) {
//                            for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
//                                if (dataSnapshot.hasChild("usd")) {
//                                    binding.csAdd.setVisibility(View.GONE);
//                                    binding.recyclerVfriendL.setVisibility(View.VISIBLE);
//                                    break;
//                                }
//                            }
//                        }
//
//                        @Override
//                        public void onCancelled(@NonNull @com.google.firebase.database.annotations.NotNull DatabaseError error) {
//
//                        }
//                    });
//
//
//                }
//                adapter.notifyDataSetChanged();
//            }
//
//            @Override
//            public void onCancelled(@NonNull DatabaseError error) {
//
//            }
//        });

        FirebaseFirestore.getInstance().collection("Users")
                .document(auth.getUid()).collection("ShowRequestedUsers")
                .document(auth.getUid()).collection("U")
                .addSnapshotListener(new EventListener<QuerySnapshot>() {
            @Override
            public void onEvent(@Nullable QuerySnapshot value, @Nullable FirebaseFirestoreException error) {
                for (DocumentChange dc : value.getDocumentChanges()) {
                    if (dc.getType() == DocumentChange.Type.ADDED) {
                        UsersModel users = dc.getDocument().toObject(UsersModel.class);
                        users.setUserId(dc.getDocument().getId());
                        list.add(users);
                       binding.csAdd.setVisibility(View.GONE);
                        binding.recyclerVfriendL.setVisibility(View.VISIBLE);
                    }
                }
                adapter.notifyDataSetChanged();
            }
        });

        return root;
    }
}