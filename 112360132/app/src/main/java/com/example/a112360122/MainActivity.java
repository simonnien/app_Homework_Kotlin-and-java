package com.example.a112360122;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;



public class MainActivity extends AppCompatActivity {

    private EditText ed_name;
    private TextView tv_text,tv_name,tv_winner,tv_mmora,tv_cmora;
    private RadioButton btn_scissor,btn_stone,btn_paper;
    private Button btn_mora;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        //連結xml元件
        ed_name=findViewById(R.id.edit_name);

        tv_text=findViewById(R.id.textView);
        tv_name=findViewById(R.id.textView3);
        tv_winner=findViewById(R.id.textView4);
        tv_mmora=findViewById(R.id.textView5);
        tv_cmora=findViewById(R.id.textView6);

        btn_scissor=findViewById(R.id.btn_scissor);
        btn_stone=findViewById(R.id.btn_stone);
        btn_paper=findViewById(R.id.btn_paper);

        btn_mora=findViewById(R.id.button);


        //start
        btn_mora.setOnClickListener(view -> {
            if(ed_name.length() <1 ){
                tv_text.setText("請輸入玩家姓名");
            }else {
                tv_name.setText(String.format("名字\n%s",ed_name.getText().toString()));

                if(btn_scissor.isChecked()){
                    tv_mmora.setText("我方出拳\n剪刀");
                }else if(btn_stone.isChecked()){
                    tv_mmora.setText("我方出拳\n石頭");
                }else {
                    tv_mmora.setText("我方出拳\n布");
                }

                int compuer_random = (int)(Math.random() * 3 );

                if(compuer_random==0){
                    tv_cmora.setText("電腦出拳\n剪刀");
                }else if(compuer_random==1){
                    tv_cmora.setText("電腦出拳\n石頭");
                }else {
                    tv_cmora.setText("電腦出拳\n布");
                }

                if((btn_scissor.isChecked() && compuer_random ==2) ||
                        (btn_stone.isChecked() && compuer_random ==0) ||
                        (btn_paper.isChecked() && compuer_random ==1)){
                    tv_winner.setText("勝利者\n"+ed_name.getText().toString());
                    tv_text.setText("恭喜您獲勝了!!!!");
                } else if((btn_scissor.isChecked() && compuer_random ==1) ||
                        (btn_stone.isChecked() && compuer_random ==2) ||
                        (btn_paper.isChecked() && compuer_random ==0)){
                    tv_winner.setText("勝利者\n電腦");
                    tv_text.setText("可惜，電腦獲勝了!");
                }else {
                    tv_winner.setText("勝利者\n平手");
                    tv_text.setText("平局，請在試一次!");
                }
            }

        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}