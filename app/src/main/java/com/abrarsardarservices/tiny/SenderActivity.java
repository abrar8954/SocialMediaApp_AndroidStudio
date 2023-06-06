package com.abrarsardarservices.tiny;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import com.abrarsardarservices.tiny.databinding.ActivitySenderBinding;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import org.jetbrains.annotations.NotNull;

import java.util.HashMap;

public class SenderActivity extends AppCompatActivity {
    String[] permissions = new String[]{Manifest.permission.CAMERA, Manifest.permission.RECORD_AUDIO};
    private int requestCode = 1;
    ActivitySenderBinding binding;
  //  long coins = 0;
    FirebaseAuth auth;
    FirebaseDatabase database;
    boolean isOkay = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding =  ActivitySenderBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

//        String profilePic = getIntent().getStringExtra("profilePic");
//        String recieveId = getIntent().getStringExtra("recieveId");

        auth = FirebaseAuth.getInstance();
        database = FirebaseDatabase.getInstance();



        String username = auth.getUid();

        if (isPermissionsGranted()) {
                    Toast.makeText(this, "permissiongranted..", Toast.LENGTH_SHORT).show();

        } else {
                    Toast.makeText(this, "permissionask", Toast.LENGTH_SHORT).show();
            askPermissions();
        }



        database.getReference().child("users")
                .orderByChild("status")
                .equalTo(0).limitToFirst(1)
                .addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull @NotNull DataSnapshot snapshot) {

                            // Not Available

                            HashMap<String, Object> room = new HashMap<>();
                            room.put("incoming", username);
                            room.put("createdBy", username);
                            room.put("isAvailable", true);
                            room.put("status", 0);

                            database.getReference()
                                    .child("users")
                                    .child(username)
                                    .setValue(room).addOnSuccessListener(new OnSuccessListener<Void>() {
                                @Override
                                public void onSuccess(Void unused) {
                                    database.getReference()
                                            .child("users")
                                            .child(username).addValueEventListener(new ValueEventListener() {
                                        @Override
                                        public void onDataChange(@NonNull @NotNull DataSnapshot snapshot) {
                                            if(snapshot.child("status").exists()) {
                                                if(snapshot.child("status").getValue(Integer.class) == 1) {

                                                    if(isOkay)
                                                        return;

                                                    isOkay = true;
                                                    Intent intent = new Intent(SenderActivity.this, CallActivity.class);
                                                    String incoming = snapshot.child("incoming").getValue(String.class);
                                                    String createdBy = snapshot.child("createdBy").getValue(String.class);
                                                    boolean isAvailable = snapshot.child("isAvailable").getValue(Boolean.class);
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
                                }
                            });

//
                    }

                    @Override
                    public void onCancelled(@NonNull @NotNull DatabaseError error) {

                    }
                });



        //   FirebaseUser currentUser = auth.getCurrentUser();


//        binding.findButton.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                if(isPermissionsGranted()) {
////                    if (coins > 5) {
//                        coins = coins - 5;
//                        database.getReference().child("profiles")
//                                .child(currentUser.getUid())
//                                .child("coins")
//                                .setValue(coins);
//                        Intent intent = new Intent(SenderActivity.this, RecieverActivity.class);
//                        startActivity(intent);
//                        // startActivity(new Intent(MainActivity.this, ConnectingActivity.class));
////                    } else {
////                        Toast.makeText(SenderActivity.this, "Insufficient Coins", Toast.LENGTH_SHORT).show();
////                    }
//                } else {
//                    askPermissions();
//                }
//            }
//        });








//        binding.loginBtn.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                String username = binding.usernameEdit.getText().toString();
//                Intent intent = new Intent(SenderActivity.this, RecieverActivity.class);
//                intent.putExtra("username", username);
//                startActivity(intent);
//            }
//        });

//        Log.d("senderrec", "senderrec " + recieveId);
//        FirebaseDatabase.getInstance().getReference().child("video_call")
//                .child(FirebaseAuth.getInstance().getUid() + recieveId).addValueEventListener(new ValueEventListener() {
//            @Override
//            public void onDataChange(@NonNull DataSnapshot snapshot) {
//                for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
//                    if (dataSnapshot.child("pickup").exists()) {
//                        if (dataSnapshot.child("pickup").getValue().toString().equals("yes")) {
////                            FirebaseDatabase.getInstance().getReference().child("Users").addListenerForSingleValueEvent(new ValueEventListener() {
////                                @Override
////                                public void onDataChange(@NonNull @NotNull DataSnapshot snapshot) {
////                                    for(DataSnapshot snapshot1 : snapshot.getChildren()){
////                                        if(snapshot1.getKey().equals(FirebaseAuth.getInstance().getUid())){
//                                            Toast.makeText(SenderActivity.this, "REject1..", Toast.LENGTH_SHORT).show();
//                                            Intent intent = new Intent(SenderActivity.this, CallActivity.class);
//                                            intent.putExtra("senderIdSeAc", dataSnapshot.child("usrIdS").getValue().toString());
//                                            intent.putExtra("recieveIdSeAc", dataSnapshot.child("usrIdR").getValue().toString());
////                                            intent.putExtra("usrname", snapshot1.child("usrName").getValue().toString());
//                                            startActivity(intent);
////                                        }
////
////                                    }
////                                }
////
////                                @Override
////                                public void onCancelled(@NonNull @NotNull DatabaseError error) {
////
////                                }
////                            });
//
//                        }
//                    }
//                }
//            }
//
//            @Override
//            public void onCancelled(@NonNull @org.jetbrains.annotations.NotNull DatabaseError error) {
//
//            }
//        });
//
//
////                .addListenerForSingleValueEvent(new ValueEventListener() {
////                    @Override
////                    public void onDataChange(@NonNull @NotNull DataSnapshot snapshot) {
////
////                    }
////
////                    @Override
////                    public void onCancelled(@NonNull @NotNull DatabaseError error) {
////
////                    }
////                });
    }

    void askPermissions() {
        ActivityCompat.requestPermissions(this, permissions, requestCode);
    }

    private boolean isPermissionsGranted() {
        for (String permission : permissions) {
            if (ActivityCompat.checkSelfPermission(this, permission) != PackageManager.PERMISSION_GRANTED)
                return false;
        }

        return true;
    }

}




//
//    String username = auth.getUid();
//
//        database.getReference().child("users")
//                .orderByChild("status")
//                .equalTo(0).limitToFirst(1)
//                .addListenerForSingleValueEvent(new ValueEventListener() {
//@Override
//public void onDataChange(@NonNull @NotNull DataSnapshot snapshot) {
//        if(snapshot.getChildrenCount() > 0) {
//        isOkay = true;
//        // Room Available
//        for(DataSnapshot childSnap : snapshot.getChildren()) {
//        database.getReference()
//        .child("users")
//        .child(childSnap.getKey())
//        .child("incoming")
//        .setValue(username);
//        database.getReference()
//        .child("users")
//        .child(childSnap.getKey())
//        .child("status")
//        .setValue(1);
//        Intent intent = new Intent(RecieverActivity.this, CallActivity.class);
//        String incoming = childSnap.child("incoming").getValue(String.class);
//        String createdBy = childSnap.child("createdBy").getValue(String.class);
//        boolean isAvailable = childSnap.child("isAvailable").getValue(Boolean.class);
//        intent.putExtra("username", username);
//        intent.putExtra("incoming", incoming);
//        intent.putExtra("createdBy", createdBy);
//        intent.putExtra("isAvailable", isAvailable);
//        startActivity(intent);
//        finish();
//        }
//        } else {
//        // Not Available
//
//        HashMap<String, Object> room = new HashMap<>();
//        room.put("incoming", username);
//        room.put("createdBy", username);
//        room.put("isAvailable", true);
//        room.put("status", 0);
//
//        database.getReference()
//        .child("users")
//        .child(username)
//        .setValue(room).addOnSuccessListener(new OnSuccessListener<Void>() {
//@Override
//public void onSuccess(Void unused) {
////                                    database.getReference()
////                                            .child("users")
////                                            .child(username).addValueEventListener(new ValueEventListener() {
////                                        @Override
////                                        public void onDataChange(@NonNull @NotNull DataSnapshot snapshot) {
////                                            if(snapshot.child("status").exists()) {
////                                                if(snapshot.child("status").getValue(Integer.class) == 1) {
////
////                                                    if(isOkay)
////                                                        return;
////
////                                                    isOkay = true;
////                                                    Intent intent = new Intent(RecieverActivity.this, CallActivity.class);
////                                                    String incoming = snapshot.child("incoming").getValue(String.class);
////                                                    String createdBy = snapshot.child("createdBy").getValue(String.class);
////                                                    boolean isAvailable = snapshot.child("isAvailable").getValue(Boolean.class);
////                                                    intent.putExtra("username", username);
////                                                    intent.putExtra("incoming", incoming);
////                                                    intent.putExtra("createdBy", createdBy);
////                                                    intent.putExtra("isAvailable", isAvailable);
////                                                    startActivity(intent);
////                                                    finish();
////                                                }
////                                            }
////                                        }
////
////                                        @Override
////                                        public void onCancelled(@NonNull @NotNull DatabaseError error) {
////
////                                        }
////                                    });
//        }
//        });
////
//        }
//        }
//
//@Override
//public void onCancelled(@NonNull @NotNull DatabaseError error) {
//
//        }
//        });