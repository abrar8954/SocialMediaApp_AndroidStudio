package com.abrarsardarservices.tiny;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.SearchView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.abrarsardarservices.tiny.Adapters.FindfriendAdapter;
import com.abrarsardarservices.tiny.Models.FindFriendModel;
import com.abrarsardarservices.tiny.databinding.ActivityFindfriendsBinding;
import com.firebase.ui.firestore.FirestoreRecyclerOptions;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.ArrayList;

//import android.content.Context;
//import android.content.SharedPreferences;
//import com.firebase.ui.database.FirebaseRecyclerOptions;
//import com.google.firebase.database.ValueEventListener;
//import com.google.firebase.firestore.DocumentChange;
//import com.google.firebase.firestore.DocumentSnapshot;
//import com.google.firebase.firestore.EventListener;
//import com.google.firebase.firestore.FieldPath;
//import com.google.firebase.firestore.FirebaseFirestoreException;
//import com.google.firebase.firestore.QuerySnapshot;
//import com.google.firestore.v1.Document;
//
//import org.jetbrains.annotations.NotNull;

public class Findfriends extends AppCompatActivity {
    ActivityFindfriendsBinding binding;
    //    FirebaseDatabase database;
    FirebaseAuth auth;
    FindfriendAdapter adapter;
    //    //    ArrayList<UsersModel> list;
    ArrayList<FindFriendModel> list1;
    String Select;
//    FirebaseFirestore firestore;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityFindfriendsBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
//        list = new ArrayList<>();
        list1 = new ArrayList<>();

        Select = getIntent().getStringExtra("select");

//        database = FirebaseDatabase.getInstance();
        auth = FirebaseAuth.getInstance();
//        firestore = FirebaseFirestore.getInstance();
//
        LinearLayoutManager layoutManager = new LinearLayoutManager(this);
//        binding.recyclerView.setLayoutManager(layoutManager);

//        String a="abc";
//        int b=12;
//        HashMap<String, Object> obj = new HashMap<>();
//        obj.put("a", a);
//        obj.put("b", b);
//
//        firestore.collection("Users").document("a").set(obj).addOnCompleteListener(new OnCompleteListener<Void>() {
//            @Override
//            public void onComplete(@NonNull @NotNull Task<Void> task) {
//                if(task.isSuccessful()){
//                    Toast.makeText(Findfriends.this, "Complete...", Toast.LENGTH_SHORT).show();
//                }else{
//                    Toast.makeText(Findfriends.this, "Not Complete...", Toast.LENGTH_SHORT).show();
//                }
//            }
//        });


//        database.getReference().child("Users").addValueEventListener(new ValueEventListener() {
//            @Override
//            public void onDataChange(@NonNull DataSnapshot snapshot) {
//                list.clear();
//
//                for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
//                    UsersModel users = dataSnapshot.getValue(UsersModel.class);
//                    users.setUserId(dataSnapshot.getKey());

//                            if (dataSnapshot.getKey().equals(auth.getUid())) {
//                                String country = users.getCountry();
//                                SharedPreferences preferences = getSharedPreferences("demo", MODE_PRIVATE);
//                                SharedPreferences.Editor editor = preferences.edit();
//
//                                editor.putString("str", country);
//                                editor.apply();
//                            }

//                    list.add(users);
//                }
//            }
//
//            @Override
//            public void onCancelled(@NonNull DatabaseError error) {
//
//            }
//        });


//        database.getReference().child("Users")
//                .addValueEventListener(new ValueEventListener() {
//                    @Override
//                    public void onDataChange(@NonNull DataSnapshot snapshot) {
//                        list1.clear();
//
//                        for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
//                            FindFriendModel users = dataSnapshot.getValue(FindFriendModel.class);
//                            users.setUserId(dataSnapshot.getKey());
//
//                            list1.add(users);
//                        }
//                    }
//
//                    @Override
//                    public void onCancelled(@NonNull DatabaseError error) {
//
//                    }
//                });


//        SharedPreferences getshrd = getSharedPreferences("demo", MODE_PRIVATE);
//        String value = getshrd.getString("str", "show");
//        Log.d("value", value);


        if (Select.equals("yes")) {

//            FirebaseFirestore.getInstance().collection("Users").whereNotEqualTo("userId", auth.getUid()).addSnapshotListener(new EventListener<QuerySnapshot>() {
//                @Override
//                public void onEvent(@Nullable QuerySnapshot value, @Nullable FirebaseFirestoreException error) {
//                    for (DocumentSnapshot document : value.getDocuments()) {
//
//                        if(document.getId().equals(auth.getUid())){
//
//                         }
//                    }
//                }
//
//            });


//            database.getReference().child("Users").addValueEventListener(new ValueEventListener() {
//                @Override
//                public void onDataChange(@NonNull DataSnapshot snapshot) {
//
//                    for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
//                        UsersModel users = dataSnapshot.getValue(UsersModel.class);
//                        users.setUserId(dataSnapshot.getKey());
//                        if (users.getUserId().equals(auth.getUid())) {
//                            String s = "No";
//                            HashMap<String, Object> obj = new HashMap<>();
//                            obj.put("notShowCurrent", s);
//                            FirebaseDatabase.getInstance().getReference().child("Users").child(users.getUserId()).updateChildren(obj);
//                        }
//                        else{
//                            String s = "Yes";
//                            HashMap<String, Object> obj = new HashMap<>();
//                            obj.put("notShowCurrent", s);
//                            FirebaseDatabase.getInstance().getReference().child("Users").child(users.getUserId()).updateChildren(obj);
//                        }
//                    }
//                }
//
//                @Override
//                public void onCancelled(@NonNull DatabaseError error) {
//
//                }
//            });
//
//            FirebaseRecyclerOptions<FindFriendModel> options =
//                    new FirebaseRecyclerOptions.Builder<FindFriendModel>()
//                            .setQuery(FirebaseDatabase.getInstance().getReference().child("Users").orderByChild("notShowCurrent").equalTo("Yes"), FindFriendModel.class)
//                            .build();
//            adapter = new FindfriendAdapter(options, list1, this);
//            binding.recyclerView.setAdapter(adapter);

//.whereEqualTo("country", "Pakistan")
// .whereEqualTo("addFriend", "1")

            // agr yeh remove hoga ya comment tou neeccha wala seaching ka code error da ga like onCreateOptionsMenu, oncretate, ondestroy etc
            FirestoreRecyclerOptions<FindFriendModel> options = new FirestoreRecyclerOptions.Builder<FindFriendModel>()
                    .setQuery(FirebaseFirestore.getInstance().collection("Users")
                            .whereNotEqualTo("userId", auth.getUid()), FindFriendModel.class)
                    .build();
            adapter = new FindfriendAdapter(options, list1, this);
            binding.recyclerView.setAdapter(adapter);

        } else {
//            FirebaseRecyclerOptions<FindFriendModel> options =
//                    new FirebaseRecyclerOptions.Builder<FindFriendModel>()
//                            .setQuery(FirebaseDatabase.getInstance().getReference().child("Users").orderByChild("sugg").equalTo("S"), FindFriendModel.class)
//                            .build();
//            adapter = new FindfriendAdapter(options, list1, this);
//            binding.recyclerView.setAdapter(adapter);

            FirestoreRecyclerOptions<FindFriendModel> options = new FirestoreRecyclerOptions.Builder<FindFriendModel>()
                    .setQuery(FirebaseFirestore.getInstance().collection("Users")
                            .whereEqualTo("sugg", "S")
                            .whereNotEqualTo("userId", auth.getUid()), FindFriendModel.class)
                    .build();
            adapter = new FindfriendAdapter(options, list1, this);
            binding.recyclerView.setAdapter(adapter);

        }

    }

    @Override
    protected void onStart() {
        super.onStart();
        adapter.startListening();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        adapter.stopListening();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.searchmenu, menu);

        MenuItem item = menu.findItem(R.id.search);

        SearchView searchView = (SearchView) item.getActionView();


        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String s) {
//                processsearch(s);
                return false;
            }

            @Override
            public boolean onQueryTextChange(String s) {
                if (!s.isEmpty()) {
//                    database.getReference().child("Users").addValueEventListener(new ValueEventListener() {
//                        @Override
//                        public void onDataChange(@NonNull DataSnapshot snapshot) {
//                            for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
//                                Log.d("dadada","dadada "+dataSnapshot.getKey());
//                                if (dataSnapshot.getKey().equals(auth.getUid())) {
//                                    Log.d("dataSnapshot", "dataSnapshot " + dataSnapshot.child("usrName").getValue());
//                                    String username = dataSnapshot.child("usrName").getValue().toString();
//                                    SharedPreferences preferences = getSharedPreferences("Uname", MODE_PRIVATE);
//                                    SharedPreferences.Editor editor = preferences.edit();
//                                    editor.putString("uname", username);
//                                    editor.apply();
//                                    break;
//                                }
//                            }
//                        }
//
//                        @Override
//                        public void onCancelled(@NonNull DatabaseError error) {
//
//                        }
//                    });
//
//                    SharedPreferences getshrd = getSharedPreferences("Uname", MODE_PRIVATE);
//                    String username = getshrd.getString("uname", "show");
//                    if (!s.equals(username)) {
                    processsearch(s);
//                    }
                } else {
                      suggestion_show();
                }
                return false;
            }
        });

        return super.onCreateOptionsMenu(menu);
    }

    private void processsearch(String s) {
//        FirebaseRecyclerOptions<FindFriendModel> options =
//                new FirebaseRecyclerOptions.Builder<FindFriendModel>()
//                        .setQuery(FirebaseDatabase.getInstance().getReference().child("Users").orderByChild("usrName").startAt(s).endAt(s + "\uf8ff"), FindFriendModel.class)
//                        .build();
//        adapter = new FindfriendAdapter(options, list1, this);
//        adapter.startListening();
//        binding.recyclerView.setAdapter(adapter);
//.orderBy("usrName").startAt(s).endAt(s + "\uf8ff")
        FirestoreRecyclerOptions<FindFriendModel> options = new FirestoreRecyclerOptions.Builder<FindFriendModel>()
                .setQuery(FirebaseFirestore.getInstance().collection("Users")
                        .whereEqualTo("usrName", s)
                        .whereNotEqualTo("userId", auth.getUid()), FindFriendModel.class)
                .build();
        adapter = new FindfriendAdapter(options, list1, this);
        adapter.startListening();
        binding.recyclerView.setAdapter(adapter);
    }

    public void suggestion_show() {
        FirestoreRecyclerOptions<FindFriendModel> options = new FirestoreRecyclerOptions.Builder<FindFriendModel>()
                .setQuery(FirebaseFirestore.getInstance().collection("Users")
                        .whereEqualTo("sugg", "S")
                        .whereNotEqualTo("userId", auth.getUid()), FindFriendModel.class)
                .build();
        adapter = new FindfriendAdapter(options, list1, this);
        adapter.startListening();
        binding.recyclerView.setAdapter(adapter);
    }
}