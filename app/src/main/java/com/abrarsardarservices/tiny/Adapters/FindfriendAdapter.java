package com.abrarsardarservices.tiny.Adapters;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.abrarsardarservices.tiny.Models.FindFriendModel;
import com.abrarsardarservices.tiny.Models.MessageModel;
import com.abrarsardarservices.tiny.Models.UsersModel;
import com.abrarsardarservices.tiny.R;
import com.firebase.ui.firestore.FirestoreRecyclerAdapter;
import com.firebase.ui.firestore.FirestoreRecyclerOptions;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.google.firebase.firestore.FirebaseFirestore;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.HashMap;

import static android.content.Context.MODE_PRIVATE;

//import com.firebase.ui.database.FirebaseRecyclerAdapter;
//import com.firebase.ui.database.FirebaseRecyclerOptions;

public class FindfriendAdapter extends FirestoreRecyclerAdapter<FindFriendModel, FindfriendAdapter.viewholder> { //FirebaseRecyclerOptions
    ArrayList<FindFriendModel> list;
    Context context;


//    public FindfriendAdapter(@NonNull @NotNull FirebaseRecyclerOptions<FindFriendModel> options, ArrayList<FindFriendModel> list, Context context) {
//        super(options);
//        this.list = list;
//        this.context = context;
//    }

    public FindfriendAdapter(@NonNull @NotNull FirestoreRecyclerOptions<FindFriendModel> options, ArrayList<FindFriendModel> list, Context context) {
        super(options);
        this.list = list;
        this.context = context;
    }

    @Override
    protected void onBindViewHolder(@NonNull @NotNull viewholder holder, int position, @NonNull @NotNull FindFriendModel friendModel) {
//       FindFriendModel findFriendModel = list.get(position);

        holder.img_friend.setImageResource(R.drawable.user);
        holder.name_friend.setText(friendModel.getUsrName());

        SharedPreferences getshrd = context.getSharedPreferences("Selectsample", MODE_PRIVATE);
        String svalue = getshrd.getString("select", "show");
        String svalue1 = getshrd.getString("select1", "show");
        if (svalue.equals("A")) {
            holder.quite_friend.setVisibility(View.GONE);

        } else {
//            if (svalue == svalue1) {
                holder.quite_friend.setVisibility(View.VISIBLE);
//            }
//            if (friendModel.getUserId().equals(FirebaseAuth.getInstance().getUid()) || svalue != svalue1) {
//                holder.itemView.setVisibility(View.GONE);
//            }
        }


        holder.add_friend.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String pushvalue = FirebaseDatabase.getInstance().getReference().child("chats")
                        .child(FirebaseAuth.getInstance().getUid() + friendModel.getUserId()).push().getKey();

                FirebaseDatabase.getInstance().getReference("Users").addValueEventListener(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull @NotNull DataSnapshot snapshot) {
                        for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
                            UsersModel users = dataSnapshot.getValue(UsersModel.class);
                            users.setPushvalue(pushvalue);
                            if (dataSnapshot.getKey().equals(FirebaseAuth.getInstance().getUid())) {
                                FirebaseFirestore.getInstance().collection("Users")  // it is using for show showrequestedusers in click portion in firebase
                                        .document(friendModel.getUserId()).collection("ShowRequestedUsers")
                                        .document(friendModel.getUserId()).collection("U").document(FirebaseAuth.getInstance().getUid()).set(users);

                                HashMap<String, Object> obj = new HashMap<>();
                                obj.put("showrequestedusers", true);
                                FirebaseFirestore.getInstance().collection("Users").document(friendModel.getUserId())
                                        .collection("CheckCondition").document(friendModel.getUserId()).update(obj);

                            } else if (dataSnapshot.getKey().equals(friendModel.getUserId())) {
                                FirebaseFirestore.getInstance().collection("Users") // it is using for show showrequestedusers in login portion in firebase
                                        .document(FirebaseAuth.getInstance().getUid()).collection("ShowRequestedUsers")
                                        .document(FirebaseAuth.getInstance().getUid()).collection("U").document(friendModel.getUserId()).set(users);

                                HashMap<String, Object> obj = new HashMap<>();
                                obj.put("showrequestedusers", true);
                                FirebaseFirestore.getInstance().collection("Users").document(FirebaseAuth.getInstance().getUid())
                                        .collection("CheckCondition").document(FirebaseAuth.getInstance().getUid()).update(obj);
                            }
                        }
                    }

                    @Override
                    public void onCancelled(@NonNull @NotNull DatabaseError error) {

                    }
                });


//                String s = "2";
//                HashMap<String, Object> obj = new HashMap<>();
//                obj.put("addFriend", s);
//                FirebaseDatabase.getInstance().getReference().child("Users").child(FirebaseAuth.getInstance().getUid()).updateChildren(obj);

                String valuea = FirebaseAuth.getInstance().getUid();
//                String valueb = friendModel.getUserId();

                SharedPreferences preferences = context.getSharedPreferences("UserId", MODE_PRIVATE);
                SharedPreferences.Editor editor = preferences.edit();
//                editor.putString("usrId", valueb);
//                editor.putString("pushval", pushvalue);
                editor.putString("sendrequest", valuea);
                editor.apply();
//                Log.d("getshrdvalue1", "getshrdvalue1 " + valueb);

                final MessageModel messageModel = new MessageModel((FirebaseAuth.getInstance().getUid() + FirebaseAuth.getInstance().getUid()), pushvalue);
                FirebaseDatabase.getInstance().getReference().child("chats")
                        .child(FirebaseAuth.getInstance().getUid() + friendModel.getUserId())
                        .child(pushvalue)
                        .setValue(messageModel).addOnSuccessListener(new OnSuccessListener<Void>() {
                    @Override
                    public void onSuccess(@NonNull Void unused) {
                        FirebaseDatabase.getInstance().getReference().child("chats")
                                .child(friendModel.getUserId() + FirebaseAuth.getInstance().getUid())
                                .child(pushvalue)
                                .setValue(messageModel).addOnSuccessListener(new OnSuccessListener<Void>() {
                            @Override
                            public void onSuccess(@NonNull Void unused) {

                            }
                        });
                    }
                });
            }
        });

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String sug = "S";
                HashMap<String, Object> obj = new HashMap<>();
                obj.put("sugg", sug);
                FirebaseFirestore.getInstance().collection("Users").document(friendModel.getUserId()).update(obj);
//                FirebaseDatabase.getInstance().getReference().child("Users").child(friendModel.getUserId()).updateChildren(obj);
            }
        });

        holder.quite_friend.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String sug = "NS";
                HashMap<String, Object> obj = new HashMap<>();
                obj.put("sugg", sug);
                FirebaseFirestore.getInstance().collection("Users").document(friendModel.getUserId()).update(obj);
                holder.itemView.setVisibility(View.GONE);
//                FirebaseDatabase.getInstance().getReference().child("Users").child(friendModel.getUserId()).updateChildren(obj);
            }
        });
    }

    @NotNull
    @Override
    public viewholder onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.findfriendsample, parent, false);
        return new viewholder(view);
    }

//    @Override
//    public int getItemCount() {
//        return 15;
//    }

    class viewholder extends RecyclerView.ViewHolder {
        ImageView img_friend;
        TextView name_friend;
        Button add_friend;
        ImageView quite_friend;

        public viewholder(@NonNull View itemView) {
            super(itemView);
            img_friend = itemView.findViewById(R.id.userImageFriend);
            name_friend = itemView.findViewById(R.id.userNameFriend);
            add_friend = itemView.findViewById(R.id.btnAddFriend);
            quite_friend = itemView.findViewById(R.id.ivQuite);

        }
    }

}