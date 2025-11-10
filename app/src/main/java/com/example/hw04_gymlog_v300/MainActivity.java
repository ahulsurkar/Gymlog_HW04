package com.example.hw04_gymlog_v300;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.hw04_gymlog_v300.database.Entities.GymLog;
import com.example.hw04_gymlog_v300.database.Entities.User;
import com.example.hw04_gymlog_v300.database.GymLogRepository;
import com.example.hw04_gymlog_v300.databinding.ActivityMainBinding;

import java.util.ArrayList;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {
    private static final String MAIN_ACTIVITY_USER_ID = "com.example.hw04_gymlog_v300.MAIN_ACTIVITY_USER_ID";
    private ActivityMainBinding binding;
    private GymLogRepository repository;
    public static final String TAG = "GYMLOG";
    private User user;
    String mExercise = "";
    double mWeight = 0.0;
    int mReps = 0;

    private int loggedInUserId=-1;

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater=getMenuInflater();
        inflater.inflate(R.menu.logout_menu,menu);
        return true;
    }

    @Override
    public boolean onPrepareOptionsMenu(Menu menu) {
        MenuItem item = menu.findItem(R.id.logoutMenuItem);

        item.setVisible(true);

        item.setTitle(user.getUsername());
        item.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() {
            @Override
            public boolean onMenuItemClick(@NonNull MenuItem menuItem) {

                showLogoutDialog();
                return false;
            }
        });
        return true;
    }
    private void showLogoutDialog(){
        AlertDialog.Builder alertbuilder= new AlertDialog.Builder(MainActivity.this);
        final AlertDialog alertDialog= alertbuilder.create();
        alertbuilder.setTitle("Logout?");
        alertbuilder.setPositiveButton("Logout", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int i) {
                logout();
            }
        });

        alertbuilder.setNegativeButton("cancel", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int i) {
                alertDialog.dismiss();
            }
        });
        alertbuilder.create().show();
    }

    private void logout() {
        startActivity(LoginActivity.LoginIntentFactory(getApplicationContext()));
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        repository= GymLogRepository.getRepository(getApplication());
        loginUser();
        if(loggedInUserId == -1){
            Intent intent = LoginActivity.LoginIntentFactory(getApplicationContext());
            startActivity(intent);
            finish();
            return;
        }
        updateDisplay();
        binding.logButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                getInformationFromDisplay();
                insertGymLogRecord();
                updateDisplay();
            }
        });
        binding.exerciseEditText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                updateDisplay();
            }
        });
        invalidateOptionsMenu();










    }

    private void loginUser() {
        // TODO

        loggedInUserId=getIntent().getIntExtra(MAIN_ACTIVITY_USER_ID,-1);
        if (loggedInUserId != -1){
            this.user=new User("Archit","Password");
        }


    }

    static Intent mainactivityIntentFactory(Context context, int UserId){
            Intent intent=new Intent(context, MainActivity.class);
            intent.putExtra(MAIN_ACTIVITY_USER_ID,UserId);
            return intent;
    }

    private void insertGymLogRecord(){
        if (mExercise.isEmpty()){
            return;
        }

        GymLog log= new GymLog(mExercise,mWeight,mReps,loggedInUserId);
        repository.insertGymLog(log);
    }
    private void getInformationFromDisplay() {
        mExercise = binding.exerciseEditText.getText().toString();

        try {
            mWeight = Double.parseDouble(binding.weightEditText.getText().toString());
        } catch (NumberFormatException e) {
            Log.d(TAG, "Error reading value from Weight edit text.");
        }

        try {
            mReps = Integer.parseInt(binding.repsEditText.getText().toString());
        } catch (NumberFormatException e) {
            Log.d(TAG, "Error reading value from reps edit text.");
        }
    }

    private void updateDisplay() {
        ArrayList<GymLog> allLogs=repository.getAllLogs();
        if (allLogs.isEmpty()){
            binding.logDisplayTextView.setText(R.string.nothing_to_show_time_to_hit_the_gym);
        }
        StringBuilder sb= new StringBuilder();
        for (GymLog log:allLogs){
            sb.append(log);
        }
        binding.logDisplayTextView.setText(sb.toString());

    }



}