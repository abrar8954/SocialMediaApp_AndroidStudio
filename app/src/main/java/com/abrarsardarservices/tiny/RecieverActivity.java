package com.abrarsardarservices.tiny;

import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.abrarsardarservices.tiny.databinding.ActivityRecieverBinding;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import org.jetbrains.annotations.NotNull;

public class RecieverActivity extends AppCompatActivity {


    ActivityRecieverBinding binding;
    String value;
    String pushvalue;
    String friendsUsername;
    String username;
    FirebaseAuth auth;
    FirebaseDatabase database;
    boolean isOkay = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityRecieverBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        auth = FirebaseAuth.getInstance();
        database = FirebaseDatabase.getInstance();

        String username = auth.getUid();



        database.getReference().child("users")
                .orderByChild("status")
                .equalTo(0).limitToFirst(1)
                .addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull @NotNull DataSnapshot snapshot) {
                        if(snapshot.getChildrenCount() > 0) {
                            isOkay = true;
                            // Room Available
                            for(DataSnapshot childSnap : snapshot.getChildren()) {
                                database.getReference()
                                        .child("users")
                                        .child(childSnap.getKey())
                                        .child("incoming")
                                        .setValue(username);
                                database.getReference()
                                        .child("users")
                                        .child(childSnap.getKey())
                                        .child("status")
                                        .setValue(1);
                                Intent intent = new Intent(RecieverActivity.this, CallActivity.class);
                                String incoming = childSnap.child("incoming").getValue(String.class);
                                String createdBy = childSnap.child("createdBy").getValue(String.class);
                                boolean isAvailable = childSnap.child("isAvailable").getValue(Boolean.class);
                                intent.putExtra("username", username);
                                intent.putExtra("incoming", incoming);
                                intent.putExtra("createdBy", createdBy);
                                intent.putExtra("isAvailable", isAvailable);
                                startActivity(intent);
                                finish();
                            }
                        }
                    }

                    @Override
                    public void onCancelled(@NonNull @NotNull DatabaseError error) {

                    }
                });

//        SharedPreferences getshrd = getSharedPreferences("UserId_ChatActivity", MODE_PRIVATE);
//        value = getshrd.getString("usrId", "show");
//        pushvalue = getshrd.getString("pushvalue", "show");
//        Log.d("pushvalueRE", "pushvalueRE " + pushvalue);

//        username = getIntent().getStringExtra("username");

//        binding.callBtn.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                friendsUsername = binding.friendNameEdit.getText().toString();
//                Intent intent = new Intent(RecieverActivity.this, CallActivity.class);
//                intent.putExtra("username1", username);
//                intent.putExtra("friendsUsername", friendsUsername);
//                startActivity(intent);
//            }
//        });

//        binding.ivCallReject.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                Toast.makeText(RecieverActivity.this, "REject1..", Toast.LENGTH_SHORT).show();
////                FirebaseDatabase.getInstance().getReference().child("video_call").addValueEventListener(new ValueEventListener() {
////                    @Override
////                    public void onDataChange(@NonNull @NotNull DataSnapshot snapshot) {
////                        for(DataSnapshot dataSnapshot : snapshot.getChildren()){
////                            Toast.makeText(RecieverActivity.this, "REject2..", Toast.LENGTH_SHORT).show();
////                        }
////                    }
////
////                    @Override
////                    public void onCancelled(@NonNull @NotNull DatabaseError error) {
////
////                    }
////                });
//
//                FirebaseDatabase.getInstance().getReference().addListenerForSingleValueEvent(new ValueEventListener() {
//                    @Override
//                    public void onDataChange(@NonNull @NotNull DataSnapshot snapshot) {
//                        for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
//                            HashMap<String, Object> obj = new HashMap<>();
//                            obj.put("status", 0);
//                            FirebaseDatabase.getInstance().getReference().child("video_call")
//                                    .child(dataSnapshot.child("usrIdS").getValue().toString() + FirebaseAuth.getInstance().getUid()).updateChildren(obj);
//                            Intent intent = new Intent(RecieverActivity.this, MainActivity.class);
//                            startActivity(intent);
//                        }
//                    }
//
//                    @Override
//                    public void onCancelled(@NonNull @NotNull DatabaseError error) {
//
//                    }
//                });
//            }
//        });
//
//        binding.ivCallPIckup.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//
////                FirebaseDatabase.getInstance().getReference().addListenerForSingleValueEvent(new ValueEventListener() {
////                    @Override
////                    public void onDataChange(@NonNull @NotNull DataSnapshot snapshot) {
////                        for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
////                            HashMap<String, Object> obj = new HashMap<>();
////                            obj.put("pickup", "yes");
////                            FirebaseDatabase.getInstance().getReference().child("video_call")
////                                    .child(dataSnapshot.child("usrIdS").getValue().toString() + FirebaseAuth.getInstance().getUid()).updateChildren(obj);
//
//                            Intent intent = new Intent(RecieverActivity.this, CallActivity.class);
//                            startActivity(intent);
////                        }
////                    }
////
////                    @Override
////                    public void onCancelled(@NonNull @NotNull DatabaseError error) {
////
////                    }
////                });
//            }
//        });

    }

}