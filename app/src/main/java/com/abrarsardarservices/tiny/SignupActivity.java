package com.abrarsardarservices.tiny;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.abrarsardarservices.tiny.Models.UsersModel;
import com.abrarsardarservices.tiny.databinding.ActivitySignupBinding;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.firestore.FirebaseFirestore;

public class SignupActivity extends AppCompatActivity {
    ActivitySignupBinding binding;
    private FirebaseAuth Auth;
    FirebaseDatabase database;
    ProgressDialog progressDialog;
    String addFriend = "1", sugg = "NS", notShowCurrent = "Yes";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivitySignupBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        Auth = FirebaseAuth.getInstance();
        database = FirebaseDatabase.getInstance();
        progressDialog = new ProgressDialog(SignupActivity.this);
        progressDialog.setTitle("Creating account");
        progressDialog.setMessage("We are creating your account");

        binding.btnSignup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                progressDialog.show();
                Auth.createUserWithEmailAndPassword
                        (binding.etEmail.getText().toString(), binding.etPassword.getText().toString()).
                        addOnCompleteListener(new OnCompleteListener<AuthResult>() {
                            @Override
                            public void onComplete(@NonNull Task<AuthResult> task) {

                                if (task.isSuccessful()) {
                                    UsersModel users = new UsersModel(binding.etUserName.getText().toString(), binding.etEmail.getText().toString(),
                                            binding.etPassword.getText().toString(), binding.etcountry.getText().toString(), addFriend, sugg, notShowCurrent);


                                    users.setNotShowCurrent(notShowCurrent);
                                    String id = task.getResult().getUser().getUid();
                                    users.setUserId(id);
                                    database.getReference().child("Users").child(id).setValue(users);
//                                    Intent intent = new Intent(SignupActivity.this, MainActivity.class);
//                                    startActivity(intent);


//                                    String id = task.getResult().getUser().getUid();
//                                    users.setUserId(id);
                                    users.setProfilepic("tyyy"); // if remove this line then showing  error after uploding profile image from profile Activity
                                    FirebaseFirestore.getInstance().collection("Users").document(id).set(users);
//
//                                    users.setShowrequestedusers(false);
//                                    FirebaseFirestore.getInstance().collection("Users").document(id).collection("CheckCondition").document(id).set(users);

                                    Intent intent = new Intent(SignupActivity.this, MainActivity.class);
                                   // Intent intent = new Intent(SignupActivity.this, SenderActivity.class);
                                    startActivity(intent);

                                    Toast.makeText(SignupActivity.this, "Account Created Successfully...", Toast.LENGTH_SHORT).show();
                                } else {
                                    Toast.makeText(SignupActivity.this, task.getException().getMessage(), Toast.LENGTH_SHORT).show();
                                }
                            }
                        });
            }
        });

        binding.tvAlreadyaccount.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(SignupActivity.this, SigninActivity.class);
                startActivity(intent);

            }
        });


    }
}