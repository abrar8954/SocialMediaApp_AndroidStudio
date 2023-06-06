package com.abrarsardarservices.tiny;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.util.Log;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.abrarsardarservices.tiny.Models.PostModel;
import com.abrarsardarservices.tiny.Models.UsersModel;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;
import com.google.firebase.storage.UploadTask;
import com.theartofdev.edmodo.cropper.CropImage;
import com.theartofdev.edmodo.cropper.CropImageView;

import org.jetbrains.annotations.NotNull;

import java.io.File;
import java.io.IOException;

public class Open_Gallery_Camera extends AppCompatActivity {
    FirebaseStorage storage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_open_gallery_camera);

        storage = FirebaseStorage.getInstance();


//        String select = getIntent().getStringExtra("userId");


//        if(select.equals("post")){
            final CharSequence[] options = {"From Camera", "From Gallery", "Get Images",
                    "Cancel"};
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setTitle("Upload:");
            builder.setItems(options, new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int item) {
                    if (options[item].equals("From Camera")) {
                        Intent intent = new Intent(MediaStore.ACTION_VIDEO_CAPTURE);

                        File f = new File(android.os.Environment
                                .getExternalStorageDirectory(), "temp.mp4");
                        intent.putExtra(MediaStore.EXTRA_OUTPUT, Uri.fromFile(f));
                        startActivityForResult(intent, 1);
                    } else if (options[item].equals("From Gallery")) {
                        // Intent intent = new
                        // Intent(Intent.ACTION_PICK,android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
                        // intent.setType("image/*");
                        // startActivityForResult(Intent.createChooser(intent,
                        // "Select File"),2);

                        Intent intent = new Intent(
                                Intent.ACTION_PICK,
                                android.provider.MediaStore.Video.Media.EXTERNAL_CONTENT_URI);
                        intent.setType("video/*");
                        startActivityForResult(intent, 2);
                        //
                        // Intent photoPickerIntent = new
                        // Intent(Intent.ACTION_PICK);
                        // photoPickerIntent.setType("image/*");
                        // startActivityForResult(photoPickerIntent, 2);

                    } else if (options[item].equals("Get Images")) {
                        CropImage.activity()
                                .setGuidelines(CropImageView.Guidelines.ON)
                                .start(Open_Gallery_Camera.this);
                    } else if (options[item].equals("Cancel")) {
                        dialog.dismiss();
                    }
                }
            });
            builder.show();
//        }else{
//            final CharSequence[] options = {"From Camera", "From Gallery","Cancel"};
//            AlertDialog.Builder builder = new AlertDialog.Builder(this);
//            builder.setTitle("Upload:");
//            builder.setItems(options, new DialogInterface.OnClickListener() {
//                @Override
//                public void onClick(DialogInterface dialog, int item) {
//                    if (options[item].equals("From Camera")) {
//                        Intent intent = new Intent(MediaStore.ACTION_VIDEO_CAPTURE);
//
//                        File f = new File(android.os.Environment
//                                .getExternalStorageDirectory(), "temp.mp4");
//                        intent.putExtra(MediaStore.EXTRA_OUTPUT, Uri.fromFile(f));
//                        startActivityForResult(intent, 1);
//                    } else if (options[item].equals("From Gallery")) {
//                        // Intent intent = new
//                        // Intent(Intent.ACTION_PICK,android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
//                        // intent.setType("image/*");
//                        // startActivityForResult(Intent.createChooser(intent,
//                        // "Select File"),2);
//
//                        Intent intent = new Intent(
//                                Intent.ACTION_PICK,
//                                android.provider.MediaStore.Video.Media.EXTERNAL_CONTENT_URI);
//                        intent.setType("video/*");
//                        startActivityForResult(intent, 2);
//                        //
//                        // Intent photoPickerIntent = new
//                        // Intent(Intent.ACTION_PICK);
//                        // photoPickerIntent.setType("image/*");
//                        // startActivityForResult(photoPickerIntent, 2);
//
//                    } else if (options[item].equals("Cancel")) {
//                        dialog.dismiss();
//                    }
//                }
//            });
//            builder.show();
//        }




    }

    // on activity result to get file from intent data
    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        Uri resultUri = null;
        if (resultCode == Activity.RESULT_OK) {
            if (requestCode == 1) {
                Toast.makeText(this, "Yes..2", Toast.LENGTH_SHORT).show();
                resultUri = data.getData();
                Log.d("Uriiii", "Uriiii " + resultUri);

                File f = new File(Environment.getExternalStorageDirectory()
                        .toString());
                for (File temp : f.listFiles()) {
                    if (temp.getName().equals("temp.mp4")) {
                        f = temp;
                        break;
                    }
                }
                String videoPath = f.getAbsolutePath();
                Log.d("SelectedVideoPathCamera", videoPath);
//                try {
////                    uploadVideo(videoPath);
//                } catch (IOException e) {
//                    e.printStackTrace();
//                }
            } else if (requestCode == 2) {
                Toast.makeText(this, "Yes..2", Toast.LENGTH_SHORT).show();
                resultUri = data.getData();
                String[] filePath = {MediaStore.Video.Media.DATA};
                Cursor c = getContentResolver().query(resultUri, filePath,
                        null, null, null);
                c.moveToFirst();
                int columnIndex = c.getColumnIndex(filePath[0]);
                String videoPath = c.getString(columnIndex);
                c.close();
                Log.d("SelectedVideoPath", videoPath);

//                PostModel postModel = new PostModel(null, resultUri.toString(), resultUri.toString(), null);
//                String pushvalue = FirebaseDatabase.getInstance().getReference().child("chats").push().getKey();
//                FirebaseFirestore.getInstance().collection("Posts")
//                        .document(FirebaseAuth.getInstance().getUid()).collection("postdata").document(pushvalue).set(postModel);

            } else if (requestCode == CropImage.CROP_IMAGE_ACTIVITY_REQUEST_CODE) {
                CropImage.ActivityResult result = CropImage.getActivityResult(data);
                if (resultCode == RESULT_OK) {
                    resultUri = result.getUri();
                    try {
                        Bitmap imageBitmap = MediaStore.Images.Media.getBitmap(this.getContentResolver(), resultUri);
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
                Toast.makeText(this, "Yes..2", Toast.LENGTH_SHORT).show();


//                FirebaseDatabase.getInstance().getReference("Users").addValueEventListener(new ValueEventListener() {
//                    @Override
//                    public void onDataChange(@NonNull @NotNull DataSnapshot snapshot) {
//                        for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
//                            UsersModel users = dataSnapshot.getValue(UsersModel.class);
////                            FirebaseFirestore.getInstance().collection("ShowedPosts").document(users.getUserId())
////                                    .collection("data").document(pushvalue).set(postModel);
//
//
//                        }
//                    }
//
//                    @Override
//                    public void onCancelled(@NonNull @NotNull DatabaseError error) {
//
//                    }
//                });


//                UsersModel postModel = new UsersModel(resultUri.toString(), "image");


                Uri finalResultUri = resultUri;
                FirebaseDatabase.getInstance().getReference("Users").addValueEventListener(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull @NotNull DataSnapshot snapshot) {
                        for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
                            UsersModel users = dataSnapshot.getValue(UsersModel.class);

                           if(dataSnapshot.getKey().equals(FirebaseAuth.getInstance().getUid())){
                               String pushvalue = FirebaseDatabase.getInstance().getReference().child("chats").push().getKey();
                               PostModel postModel = new PostModel(finalResultUri.toString(), "image");
                               postModel.setUserId(FirebaseAuth.getInstance().getUid());
                               postModel.setPushvalue(pushvalue);
                               postModel.setUsrName(users.getUsrName());//dataSnapshot.child("usrName").getValue().toString()
                               FirebaseFirestore.getInstance().collection("AllPosts").document(pushvalue).set(postModel);
                               FirebaseFirestore.getInstance().collection("Posts")
                                       .document(FirebaseAuth.getInstance().getUid()).collection("postdata").document(pushvalue).set(postModel);
                           }

                        }
                    }

                    @Override
                    public void onCancelled(@NonNull @NotNull DatabaseError error) {

                    }
                });




            }

            if(requestCode != CropImage.CROP_IMAGE_ACTIVITY_REQUEST_CODE){
                String pushvalue = FirebaseDatabase.getInstance().getReference().child("chats").push().getKey();
                StorageReference reference = storage.getReference().child("Users_Data")
                        .child(FirebaseAuth.getInstance().getUid()).child("Photos").child(pushvalue);
                reference.putFile(resultUri).addOnSuccessListener(new OnSuccessListener<UploadTask.TaskSnapshot>() {
                    @Override
                    public void onSuccess(@NonNull UploadTask.TaskSnapshot taskSnapshot) {
                        reference.getDownloadUrl().addOnSuccessListener(new OnSuccessListener<Uri>() {
                            @Override
                            public void onSuccess(@NonNull Uri uri) {

//                                UsersModel postModel = new UsersModel("video", uri.toString(), uri.toString());
//                            FirebaseDatabase.getInstance().getReference().child("Posts")
//                                    .child(FirebaseAuth.getInstance().getUid()).child(pushvalue).setValue(postModel); //.child("post").setValue(uri.toString())
                                FirebaseDatabase.getInstance().getReference("Users").addValueEventListener(new ValueEventListener() {
                                    @Override
                                    public void onDataChange(@NonNull @NotNull DataSnapshot snapshot) {
                                        for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
                                            UsersModel users = dataSnapshot.getValue(UsersModel.class);

                                            if(dataSnapshot.getKey().equals(FirebaseAuth.getInstance().getUid())){
                                                String pushvalue = FirebaseDatabase.getInstance().getReference().child("chats").push().getKey();
                                                PostModel postModel = new PostModel("video", uri.toString(), uri.toString());
                                                postModel.setUserId(FirebaseAuth.getInstance().getUid());
                                                postModel.setPushvalue(pushvalue);
                                                postModel.setUsrName(users.getUsrName());//dataSnapshot.child("usrName").getValue().toString()
                                                FirebaseFirestore.getInstance().collection("AllPosts").document(pushvalue).set(postModel);
                                                FirebaseFirestore.getInstance().collection("AllVideos").document(pushvalue).set(postModel);
                                                FirebaseFirestore.getInstance().collection("Posts")
                                                        .document(FirebaseAuth.getInstance().getUid()).collection("postdata").document(pushvalue).set(postModel);
                                            }

                                        }
                                    }

                                    @Override
                                    public void onCancelled(@NonNull @NotNull DatabaseError error) {

                                    }
                                });


                            }
                        });
                    }
                });
            }

        }
    }
}