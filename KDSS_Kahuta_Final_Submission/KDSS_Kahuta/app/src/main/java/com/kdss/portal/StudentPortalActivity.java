package com.kdss.portal;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class StudentPortalActivity extends AppCompatActivity {

    private GeminiHelper geminiHelper;
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        sessionManager = new SessionManager(this);
        String currentRole = sessionManager.getUserRole();
        if (!sessionManager.isLoggedIn() || !(SessionManager.ROLE_STUDENT.equals(currentRole) || SessionManager.ROLE_ADMIN.equals(currentRole))) {
            Toast.makeText(this, "Unauthorized access. Please sign in with valid role.", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
            return;
        }
        setContentView(R.layout.activity_student_portal);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Student Portal");
            getSupportActionBar().setSubtitle("Offline sample data • No live school records");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        geminiHelper = new GeminiHelper();

        EditText etQuestion = findViewById(R.id.etStudentQuestion);
        Button btnAskAI = findViewById(R.id.btnAskStudentAI);
        ProgressBar pbAI = findViewById(R.id.pbStudentAI);
        TextView tvDetails = findViewById(R.id.tvStudentFeatureDetails);

        Button btnAttendance = findViewById(R.id.btnStudentAttendance);
        Button btnResults = findViewById(R.id.btnStudentResults);
        Button btnTimetable = findViewById(R.id.btnStudentTimetable);
        Button btnAssignments = findViewById(R.id.btnStudentAssignments);
        Button btnFee = findViewById(R.id.btnStudentFee);

        // AI Study Assistant Action
        btnAskAI.setOnClickListener(v -> {
            String question = etQuestion.getText().toString().trim();
            if (question.isEmpty()) {
                Toast.makeText(this, "Please type a study question first.", Toast.LENGTH_SHORT).show();
                return;
            }

            String prompt = "You are a helpful school tutor for KDSS students. Explain this clearly and concisely with an example: " + question;

            btnAskAI.setEnabled(false);
            pbAI.setVisibility(View.VISIBLE);
            tvDetails.setText("AI Tutor is preparing your explanation...");

            geminiHelper.askAI(prompt, new GeminiHelper.AIResponseCallback() {
                @Override
                public void onSuccess(String reply) {
                    runOnUiThread(() -> {
                        pbAI.setVisibility(View.GONE);
                        btnAskAI.setEnabled(true);
                        tvDetails.setText("AI Tutor Answer:\n\n" + reply);
                    });
                }

                @Override
                public void onError(String error) {
                    runOnUiThread(() -> {
                        pbAI.setVisibility(View.GONE);
                        btnAskAI.setEnabled(true);
                        tvDetails.setText("AI Error: " + error);
                    });
                }
            });
        });

        // Standard Student Portal Features
        btnAttendance.setOnClickListener(v ->
                tvDetails.setText("Attendance Overview:\n• Total Classes: 120\n• Attended: 112 (93.3%)\n• Status: Eligible for Exams"));

        btnResults.setOnClickListener(v ->
                tvDetails.setText("Latest Exam Results:\n• Mathematics: 92/100 (A+)\n• Physics: 88/100 (A)\n• Computer Science: 95/100 (A+)"));

        btnTimetable.setOnClickListener(v ->
                tvDetails.setText("Today's Class Timetable:\n• 08:30 AM - Mathematics (Room 101)\n• 10:00 AM - Physics Lab\n• 11:30 AM - Computer Science"));

        btnAssignments.setOnClickListener(v ->
                tvDetails.setText("Pending Assignments:\n• Physics Lab Report (Due: Friday)\n• Data Structures Worksheet (Due: Monday)"));

        btnFee.setOnClickListener(v ->
                tvDetails.setText("Fee Status:\n• Current Term Challan: Paid\n• Next Due Date: 10th of Next Month"));
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_portal, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.action_logout) {
            sessionManager.logout();
            Intent intent = new Intent(this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
            return true;
        } else if (id == R.id.action_dashboard) {
            startActivity(new Intent(this, PortalActivity.class));
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
