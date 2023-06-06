package com.abrarsardarservices.tiny.Adapters;

import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.RecyclerView;

import com.abrarsardarservices.tiny.Models.MessageModel;
import com.abrarsardarservices.tiny.R;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.firestore.DocumentChange;
import com.google.firebase.firestore.EventListener;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.FirebaseFirestoreException;
import com.google.firebase.firestore.QuerySnapshot;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.HashMap;

import static android.content.Context.MODE_PRIVATE;

public class ChatAdapter extends RecyclerView.Adapter {

    ArrayList<MessageModel> messageModels;
    Context context;
    String recId;
    int RECIEVER_VIEW_TYPE = 1, SENDER_VIEW_TYPE = 2, FRIEND_REQUEST_VIEW_TYPE = 3, NO_View = 4;
    String drecieveId;


    public ChatAdapter(ArrayList<MessageModel> messageModels, Context context, String recId, String drecieveId) {
        this.messageModels = messageModels;
        this.context = context;
        this.recId = recId;
        this.drecieveId = drecieveId;
        Log.d("rrrrrrrr3", "rrrrrrrr3 " + drecieveId);
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        if (viewType == SENDER_VIEW_TYPE) {
            View view = LayoutInflater.from(context).inflate(R.layout.sample_sender, parent, false);
            return new SenderViewHolder(view);
        } else if (viewType == FRIEND_REQUEST_VIEW_TYPE) {
            View view = LayoutInflater.from(context).inflate(R.layout.sample_send_request, parent, false);
            return new RequestViewHolder(view);
        } else if (viewType == NO_View) {
            View view = LayoutInflater.from(context).inflate(R.layout.sample_noview, parent, false);
            return new NoviewViewHolder(view);
        } else {
            View view = LayoutInflater.from(context).inflate(R.layout.sample_reciever, parent, false);
            return new RecieverViewHolder(view);

        }
    }

    @Override
    public int getItemViewType(int position) {
        Log.d("rrrrrrrr4", "rrrrrrrr4 " + drecieveId);
        Log.d("valll", "valll " + messageModels.get(position).getuId());

        if (messageModels.get(position).getuId().equals(FirebaseAuth.getInstance().getUid())) {
            return SENDER_VIEW_TYPE;//=2

        } else if (messageModels.get(position).getuId().equals(drecieveId)) {
            return FRIEND_REQUEST_VIEW_TYPE;

        } else if (messageModels.get(position).getuId().equals("AddFriend")) {
            return NO_View; //send friend request ka error ka liya no_vie ko elese ma use karo

        } else {
            return RECIEVER_VIEW_TYPE;//=1
        }
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        MessageModel messageModel = messageModels.get(position);

        holder.itemView.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {
                new AlertDialog.Builder(context)
                        .setTitle("Delete")
                        .setMessage("Are you sure you want to delete this message")
                        .setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                FirebaseDatabase database = FirebaseDatabase.getInstance();
                                String senderroom = FirebaseAuth.getInstance().getUid() + recId;
                                database.getReference().child("chats").child(senderroom)
                                        .child(messageModel.getMessageId())
                                        .setValue(null);
                            }
                        }).setNegativeButton("No", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.dismiss();
                    }
                }).show();
                return false;
            }
        });

        if (holder.getClass() == SenderViewHolder.class) {
            ((SenderViewHolder) holder).sender_message.setText(messageModel.getMessage());
        } else if (holder.getClass() == RecieverViewHolder.class) {
            if (messageModel.getMessage() == null) {
//                ((RecieverViewHolder) holder).reciever_message.setText("Hi!");
            } else {
                ((RecieverViewHolder) holder).reciever_message.setText(messageModel.getMessage());
            }
        } else if (holder.getClass() == RequestViewHolder.class) {
            ((RequestViewHolder) holder).add_friend.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    SharedPreferences getshrd = context.getSharedPreferences("UserId", MODE_PRIVATE);
//                    String value = getshrd.getString("usrId", "show");
//                    String pushvalue = getshrd.getString("pushval", "show");
                    String value1 = getshrd.getString("sendrequest", "show");
//                    Log.d("getshrdvalue", "getshrdvalue " + value);

                    FirebaseFirestore.getInstance().collection("Users")  // it is using for show showrequestedusers in click portion in firebase
                            .document(FirebaseAuth.getInstance().getUid()).collection("ShowRequestedUsers")
                            .document(FirebaseAuth.getInstance().getUid()).collection("U").addSnapshotListener(new EventListener<QuerySnapshot>() {
                        @Override
                        public void onEvent(@Nullable QuerySnapshot value, @Nullable FirebaseFirestoreException error) {
                            for (DocumentChange dc : value.getDocumentChanges()) {
                                if (dc.getType() == DocumentChange.Type.ADDED) {
                                    if (dc.getDocument().get("pushvalue").equals(messageModel.getPushvalue())) {
                                        String s = "AddFriend";
                                        HashMap<String, Object> obj = new HashMap<>();
                                        obj.put("uId", s);

                                        // addfriend error ka liya pehla pushvalue firebase ma store karo phir wahan se get karo: yeh error resolved hogaya ha
                                        FirebaseDatabase.getInstance().getReference().child("chats").child(FirebaseAuth.getInstance().getUid() + value1).child(messageModel.getPushvalue()).updateChildren(obj);
                                        Toast.makeText(context, "add..", Toast.LENGTH_SHORT).show();
                                    }
                                }
                            }
                        }
                    });


                }
            });

            ((RequestViewHolder) holder).CA_NotAdd.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    SharedPreferences getshrd = context.getSharedPreferences("UserId", MODE_PRIVATE);
//                    String value = getshrd.getString("usrId", "show");
                    String pushvalue = getshrd.getString("pushval", "show");
                    String value1 = getshrd.getString("sendrequest", "show");
//                    Log.d("getshrdvalue", "getshrdvalue " + value);
//
//                    String s = "1";
//                    HashMap<String, Object> obj = new HashMap<>();
//                    obj.put("addFriend", s);
//
//                    FirebaseDatabase.getInstance().getReference().child("Users").child(value).updateChildren(obj);

                    FirebaseFirestore.getInstance().collection("Users")  // it is using for show showrequestedusers in click portion in firebase
                            .document(FirebaseAuth.getInstance().getUid()).collection("ShowRequestedUsers")
                            .document(FirebaseAuth.getInstance().getUid()).collection("U").addSnapshotListener(new EventListener<QuerySnapshot>() {
                        @Override
                        public void onEvent(@Nullable QuerySnapshot value, @Nullable FirebaseFirestoreException error) {
                            for (DocumentChange dc : value.getDocumentChanges()) {
                                if (dc.getType() == DocumentChange.Type.ADDED) {
                                    if (dc.getDocument().get("pushvalue").equals(messageModel.getPushvalue())) {

                                        // addfriend error ka liya pehla pushvalue firebase ma store karo phir wahan se get karo
                                        FirebaseDatabase.getInstance().getReference().child("chats").child(FirebaseAuth.getInstance().getUid() + value1).child(messageModel.getPushvalue()).setValue(null);
                                        Toast.makeText(context, "Deleted1..", Toast.LENGTH_SHORT).show();
                                    }
                                }
                            }
                        }
                    });

                    FirebaseFirestore.getInstance().collection("Users")
                            .document(FirebaseAuth.getInstance().getUid())
                            .collection("ShowRequestedUsers").document(FirebaseAuth.getInstance().getUid())
                            .collection("U").document(value1).delete().addOnCompleteListener(new OnCompleteListener<Void>() {
                        @Override
                        public void onComplete(@NonNull @NotNull Task<Void> task) {
                            if (task.isSuccessful()) {
                                Toast.makeText(context, "Deleted2...", Toast.LENGTH_SHORT).show();
                            }
                        }
                    });

                    FirebaseFirestore.getInstance().collection("Users")
                            .document(value1)
                            .collection("ShowRequestedUsers").document(value1)
                            .collection("U").document(FirebaseAuth.getInstance().getUid()).delete().addOnCompleteListener(new OnCompleteListener<Void>() {
                        @Override
                        public void onComplete(@NonNull @NotNull Task<Void> task) {
                            if (task.isSuccessful()) {
                                Toast.makeText(context, "Deleted3...", Toast.LENGTH_SHORT).show();
                            }
                        }
                    });


//                    Log.d("getshrdvalue", "getshrdvalue " + FirebaseAuth.getInstance().getUid() + value1);
//                    Log.d("getshrdvalue", "getshrdvalue " + pushvalue);
//                    FirebaseDatabase.getInstance().getReference().child("chats").child(FirebaseAuth.getInstance().getUid() + value1).child(pushvalue).setValue(null);
//                    Toast.makeText(context, "hello..", Toast.LENGTH_SHORT).show();
                }
            });
        } else {

        }
    }

    @Override
    public int getItemCount() {
        return messageModels.size();
    }

    public class RecieverViewHolder extends RecyclerView.ViewHolder {
        TextView reciever_message, reciever_time;

        public RecieverViewHolder(@NonNull View itemView) {
            super(itemView);

            reciever_message = itemView.findViewById(R.id.reciever_text);
            reciever_time = itemView.findViewById(R.id.reciever_time);
        }
    }

    public class SenderViewHolder extends RecyclerView.ViewHolder {
        TextView sender_message, sender_time;

        public SenderViewHolder(@NonNull View itemView) {
            super(itemView);

            sender_message = itemView.findViewById(R.id.sender_text);
            sender_time = itemView.findViewById(R.id.sender_time);
        }
    }

    public class RequestViewHolder extends RecyclerView.ViewHolder {
        TextView CA_NotAdd, block, add_friend;

        public RequestViewHolder(@NonNull View itemView) {
            super(itemView);

            CA_NotAdd = itemView.findViewById(R.id.tv_CA_NotAdd);
            block = itemView.findViewById(R.id.tvBlock);
            add_friend = itemView.findViewById(R.id.tvAddFriend);
        }
    }

    public class NoviewViewHolder extends RecyclerView.ViewHolder {
        //        TextView noview;
        public NoviewViewHolder(@NonNull View itemView) {
            super(itemView);
//            noview = itemView.findViewById(R.id.tv_noview);
        }
    }

}
