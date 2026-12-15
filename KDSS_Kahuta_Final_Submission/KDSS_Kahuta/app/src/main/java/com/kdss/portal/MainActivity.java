package com.kdss.portal;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
public class MainActivity extends AppCompatActivity {
 @Override protected void onCreate(Bundle state){super.onCreate(state); setContentView(R.layout.activity_welcome);
  if(new SessionManager(this).isLoggedIn()){startActivity(new Intent(this,PortalActivity.class));finish();return;}
  bind(R.id.btnStudentPortal,SessionManager.ROLE_STUDENT);bind(R.id.btnTeacherPortal,SessionManager.ROLE_TEACHER);bind(R.id.btnAdminPortal,SessionManager.ROLE_ADMIN);bind(R.id.btnParentPortal,SessionManager.ROLE_PARENT);
  findViewById(R.id.btnGeneralDashboard).setOnClickListener(v->startActivity(new Intent(this,PortalActivity.class)));
  androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(findViewById(android.R.id.content),(v,i)->{androidx.core.graphics.Insets bars=i.getInsets(androidx.core.view.WindowInsetsCompat.Type.systemBars());v.setPadding(bars.left,bars.top,bars.right,bars.bottom);return i;});
 }
 void bind(int id,String role){findViewById(id).setOnClickListener(v->{Intent i=new Intent(this,LoginActivity.class);i.putExtra("selected_role",role);startActivity(i);});}
}
