package com.abrarsardarservices.tiny;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.abrarsardarservices.tiny.Adapters.ChatAdapter;
import com.abrarsardarservices.tiny.Models.MessageModel;
import com.abrarsardarservices.tiny.databinding.ActivityChatBinding;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.google.firebase.storage.FirebaseStorage;
import com.squareup.picasso.Picasso;

import java.util.ArrayList;

public class ChatActivity extends AppCompatActivity {
    ActivityChatBinding binding;
    FirebaseAuth auth;
    FirebaseDatabase database;
    FirebaseStorage storage;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityChatBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        getSupportActionBar().hide();
        auth = FirebaseAuth.getInstance();
        database = FirebaseDatabase.getInstance();

        storage = FirebaseStorage.getInstance();

        final String senderId = auth.getUid();
        String recieveId = getIntent().getStringExtra("userId");
        String drecieveId = recieveId + recieveId;

        String userName = getIntent().getStringExtra("userName");
        String profilePic = getIntent().getStringExtra("profilePic");

        binding.UserNameChat.setText(userName);
        Picasso.get().load(profilePic).placeholder(R.drawable.user).into(binding.profileImageChat1);

        binding.backArrow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ChatActivity.this, MainActivity.class);
                startActivity(intent);
            }
        });

        final ArrayList<MessageModel> messageModels = new ArrayList<>();
        final ChatAdapter messageAdapter = new ChatAdapter(messageModels, this, recieveId, drecieveId);
        //binding.chatActivityRecyclerView.setAdapter(messageAdapter);

        LinearLayoutManager layoutManager = new LinearLayoutManager(this);
        //binding.chatActivityRecyclerView.setLayoutManager(layoutManager);

        String senderRoom = senderId + recieveId;
        String recieverRoom = recieveId + senderId;

        database.getReference().child("chats").child(senderRoom).addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                messageModels.clear();
                for (DataSnapshot snapshot1 : snapshot.getChildren()) {
                    MessageModel model = snapshot1.getValue(MessageModel.class);
                    model.setMessageId(snapshot1.getKey());
                    messageModels.add(model);
                }
                messageAdapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });

//        binding.sendarrow.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                String message = binding.etText.getText().toString();
//                final MessageModel messageModel;
//                messageModel = new MessageModel(message, senderId, new Date().getTime());
////                messageModel.setTimestamp(new Date().getTime());
//
//                binding.etText.setText("");
//                database.getReference().child("chats")
//                        .child(senderRoom)
//                        .push()
//                        .setValue(messageModel).addOnSuccessListener(new OnSuccessListener<Void>() {
//                    @Override
//                    public void onSuccess(@NonNull Void unused) {
//                        database.getReference().child("chats")
//                                .child(recieverRoom)
//                                .push()
//                                .setValue(messageModel).addOnSuccessListener(new OnSuccessListener<Void>() {
//                            @Override
//                            public void onSuccess(@NonNull Void unused) {
//
//                            }
//                        });
//                    }
//                });
//            }
//        });
//
        binding.ivVideoCall.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
////                String pushvalue = FirebaseDatabase.getInstance().getReference().child("video_call").push().getKey();
//                SharedPreferences preferences = getSharedPreferences("UserId_ChatActivity", MODE_PRIVATE);
//                SharedPreferences.Editor editor = preferences.edit();
//                editor.putString("usrId", FirebaseAuth.getInstance().getUid());
////                editor.putString("pushvalue", pushvalue);
//                editor.apply();
//
//
//                //.child(pushvalue)
//                HashMap<String, Object> obj1 = new HashMap<>();
//                obj1.put("status", 1);
//                obj1.put("usrIdS", FirebaseAuth.getInstance().getUid());
//                obj1.put("usrIdR", recieveId);
////                obj1.put("pushvalue", pushvalue);
//                FirebaseDatabase.getInstance().getReference().child("video_call")
//                        .child(FirebaseAuth.getInstance().getUid() + recieveId).setValue(obj1);
//
//                Log.d("chatrecieve","chatrecieve " + recieveId);
//                    Intent intent = new Intent(ChatActivity.this, SenderActivity.class);
//                    intent.putExtra("profilePic", profilePic);
//                    intent.putExtra("recieveId", recieveId);
//                    intent.putExtra("senderId", FirebaseAuth.getInstance().getUid());
//                    startActivity(intent);



                    Intent intent = new Intent(ChatActivity.this, SenderActivity.class);
                    startActivity(intent);

            }
        });

    }

}