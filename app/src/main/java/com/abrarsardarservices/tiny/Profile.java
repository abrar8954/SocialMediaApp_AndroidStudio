package com.abrarsardarservices.tiny;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Log;
import android.view.View;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.abrarsardarservices.tiny.Models.PostModel;
import com.abrarsardarservices.tiny.Models.UsersModel;
import com.abrarsardarservices.tiny.databinding.ActivityProfileBinding;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.DocumentChange;
import com.google.firebase.firestore.EventListener;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.FirebaseFirestoreException;
import com.google.firebase.firestore.QuerySnapshot;
import com.theartofdev.edmodo.cropper.CropImage;
import com.theartofdev.edmodo.cropper.CropImageView;

import java.io.IOException;
import java.util.HashMap;

public class Profile extends AppCompatActivity {
    ActivityProfileBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityProfileBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.profileimage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                CropImage.activity()
                        .setGuidelines(CropImageView.Guidelines.ON)
                        .start(Profile.this);
            }
        });


//        binding.btSave.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                String uname = binding.Uname.getText().toString();
//                String about = binding.About.getText().toString();
//
//                HashMap<String, Object> obj = new HashMap<>();
//                obj.put("usrName", uname);
//                obj.put("about", about);
//                FirebaseFirestore.getInstance().collection("Users").document(FirebaseAuth.getInstance().getUid()).update(obj);
//            }
//        });

        FirebaseFirestore.getInstance().collection("Users").addSnapshotListener(new EventListener<QuerySnapshot>() {
            @Override
            public void onEvent(@Nullable QuerySnapshot value, @Nullable FirebaseFirestoreException error) {
                for (DocumentChange dc : value.getDocumentChanges()) {
                    if (dc.getType() == DocumentChange.Type.ADDED) {
                        if (dc.getDocument().getId().equals(FirebaseAuth.getInstance().getUid())) {
                            String show_profile = null;
                            if (dc.getDocument().get("profilepic") == null) {
                                show_profile = "false";
                            } else
                                show_profile = "true";
                            SharedPreferences preferences = getSharedPreferences("Show_Profilw", MODE_PRIVATE);
                            SharedPreferences.Editor editor = preferences.edit();
                            editor.putString("val", show_profile);
                            editor.apply();
                        }

                    }
                }
            }
        });

        SharedPreferences getshrd = getSharedPreferences("Show_Profilw", MODE_PRIVATE);
        String show_profile = getshrd.getString("val", "show");

        if (show_profile.equals("true")) {
            show_profile();
        }


//        FirebaseDatabase.getInstance().getReference().child("Users").addValueEventListener(new ValueEventListener() {
//            @Override
//            public void onDataChange(@NonNull @NotNull DataSnapshot snapshot) {
//                for(DataSnapshot dataSnapshot : snapshot.getChildren()){
//                    UsersModel usersModel = dataSnapshot.getValue(UsersModel.class);
//                    binding.imgProfilePart.setImageURI(Uri.parse(usersModel.getProfilepic()));
//                    binding.Uname.setText(usersModel.getUsrName());
//                    binding.About.setText(usersModel.getAbout());
//                }
//
//            }
//
//            @Override
//            public void onCancelled(@NonNull @NotNull DatabaseError error) {
//
//            }
//        });

    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == CropImage.CROP_IMAGE_ACTIVITY_REQUEST_CODE) {
            CropImage.ActivityResult result = CropImage.getActivityResult(data);
            if (resultCode == RESULT_OK) {
                Uri resultUri = result.getUri();
                try {
                    Bitmap imageBitmap = MediaStore.Images.Media.getBitmap(this.getContentResolver(), resultUri);
                } catch (IOException e) {
                    e.printStackTrace();
                }
//                UsersModel usersModel = new UsersModel(resultUri.toString());
//               PostModel postModel = new PostModel(resultUri.toString());
//                postModel.setProfilepic(usersModel.getProfilepic());
//                FirebaseDatabase.getInstance().getReference().child("Users")
//                        .child(FirebaseAuth.getInstance().getUid()).setValue(usersModel);
                String resul = resultUri.toString();
                HashMap<String, Object> obj = new HashMap<>();
                obj.put("profilepic", resul);
                FirebaseFirestore.getInstance().collection("Users").document(FirebaseAuth.getInstance().getUid()).update(obj);
//                FirebaseFirestore.getInstance().collection("Posts").document(FirebaseAuth.getInstance().getUid()).set(postModel);
                show_profile();
                update_profile(resultUri.toString());
            }

        }
    }

    void show_profile() {
        FirebaseFirestore.getInstance().collection("Users").addSnapshotListener(new EventListener<QuerySnapshot>() {
            @Override
            public void onEvent(@Nullable QuerySnapshot value, @Nullable FirebaseFirestoreException error) {
                for (DocumentChange dc : value.getDocumentChanges()) {
                    if (dc.getType() == DocumentChange.Type.ADDED) {
                        if (dc.getDocument().getId().equals(FirebaseAuth.getInstance().getUid())) {
                            UsersModel usersModel = dc.getDocument().toObject(UsersModel.class);
                            Log.d("rtrtr", usersModel.getProfilepic());
                          //  binding.imgProfilePart.setImageURI(Uri.parse(usersModel.getProfilepic()));
                            binding.Uname.setText(usersModel.getUsrName());
                            binding.About.setText(usersModel.getAbout());
                        }

                    }
                }
            }
        });
    }

    void update_profile(String resultUri) {
        FirebaseFirestore.getInstance().collection("AllPosts").whereEqualTo("userId", FirebaseAuth.getInstance().getUid())
                .addSnapshotListener(new EventListener<QuerySnapshot>() {
                    @Override
                    public void onEvent(@Nullable QuerySnapshot value, @Nullable FirebaseFirestoreException error) {
                        for (DocumentChange dc : value.getDocumentChanges()) {
                            if (dc.getType() == DocumentChange.Type.ADDED) {
                                PostModel postModel = dc.getDocument().toObject(PostModel.class);
                                postModel.setProfilepic(resultUri);
                                HashMap<String, Object> obj = new HashMap<>();
                                obj.put("profilepic", resultUri);
                                FirebaseFirestore.getInstance().collection("AllPosts").document(dc.getDocument().get("pushvalue").toString()).update(obj);
                            }
                        }
                    }
                });
    }
}