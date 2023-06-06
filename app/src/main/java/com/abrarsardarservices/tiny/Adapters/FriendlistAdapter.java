package com.abrarsardarservices.tiny.Adapters;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.abrarsardarservices.tiny.ChatActivity;
import com.abrarsardarservices.tiny.Models.UsersModel;
import com.abrarsardarservices.tiny.R;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.squareup.picasso.Picasso;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class FriendlistAdapter extends RecyclerView.Adapter<FriendlistAdapter.viewholder>{

    ArrayList<UsersModel> list;
    Context context;

    public FriendlistAdapter(ArrayList<UsersModel> list, Context context) {
        this.list = list;
        this.context = context;
    }

    @NonNull
    @NotNull
    @Override
    public viewholder onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.friendlistsample, parent, false);
        return new viewholder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull @NotNull viewholder holder, int position) {
        final UsersModel users = list.get(position);

//        Picasso.get().load(users.getProfilepic()).placeholder(R.drawable.user).into(holder.img_Flist);
//        holder.img_chat.setImageResource(model.getProfilepic());
        holder.name_Flist.setText(users.getUsrName());

//        DatabaseReference rootRef = FirebaseDatabase.getInstance().getReference().child("chats")
//                .child(FirebaseAuth.getInstance().getUid() + users.getUserId());
//        rootRef.addListenerForSingleValueEvent(new ValueEventListener() {
//            @Override
//            public void onDataChange(DataSnapshot snapshot) {
//                if (snapshot.hasChild("timestamp")) {
//                    //get last message from firebase
//                    FirebaseDatabase.getInstance().getReference().child("chats")
//                            .child(FirebaseAuth.getInstance().getUid() + users.getUserId())
//                            .orderByChild("timestamp")
//                            .limitToLast(1)
//                            .addListenerForSingleValueEvent(new ValueEventListener() {
//                                @Override
//                                public void onDataChange(@NonNull DataSnapshot snapshot) {
//                                    if (snapshot.hasChildren()) {
//                                        for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
//                                            holder.message_Flist.setText(dataSnapshot.child("message").getValue().toString());
//                                        }
//                                    }
//                                }
//
//                                @Override
//                                public void onCancelled(@NonNull DatabaseError error) {
//
//                                }
//                            });
//                }
//            }
//
//            @Override
//            public void onCancelled(@NonNull @com.google.firebase.database.annotations.NotNull DatabaseError error) {
//
//            }
//        });


////        holder.message_chat.setText(model.getMessage());
////        holder.time_chat.setText(model.getTime());
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(context, ChatActivity.class);
                intent.putExtra("userId", users.getUserId());
//                Log.d("chatadapteruserid", users.getUserId());
//                intent.putExtra("profilePic", users.getProfilepic());
                intent.putExtra("userName", users.getUsrName());
                context.startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public class viewholder extends RecyclerView.ViewHolder {
        ImageView img_Flist;
        TextView name_Flist, message_Flist, time_Flist;

        public viewholder(@NonNull View itemView) {
            super(itemView);

            img_Flist = itemView.findViewById(R.id.userImageFlist);
            name_Flist = itemView.findViewById(R.id.userNameFlist);
            message_Flist = itemView.findViewById(R.id.tvFlistsampleMessage);
            time_Flist = itemView.findViewById(R.id.tvTimeFlist);
        }
    }
}
