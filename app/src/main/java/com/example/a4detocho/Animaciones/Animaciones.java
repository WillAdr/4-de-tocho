package com.example.a4detocho.Animaciones;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.a4detocho.Inicio.MainActivity;
import com.example.a4detocho.R;
public class Animaciones extends AppCompatActivity implements View.OnClickListener {
    ImageView ivejexx,ivejeyy,ivalphaa,ivrotationn;
    ImageView ivtodoo, ivbuclee,ivscalee;
    Button btejexx, btejeyy,btalphaa,btrotationn;
    Button btodoo,btbuclee,btscalee;
    Button volver,adiosgato;
    ImageView gato;
    ObjectAnimator animatorx,animatory,animatoralpha,animatorrotation,
            animatorgator,animatorgatoa;
    long animationduration = 1000;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_animaciones);

        ivejexx = findViewById(R.id.ivejex);
        ivejeyy = findViewById(R.id.ivejey);
        ivalphaa = findViewById(R.id.ivalpha);
        ivrotationn = findViewById(R.id.ivrotation);
        ivtodoo = findViewById(R.id.ivtodo);
        ivbuclee = findViewById(R.id.ivbucle);
        ivscalee = findViewById(R.id.ivscale);

        volver = findViewById(R.id.volvera);
        volver.setOnClickListener(this);

        adiosgato = findViewById(R.id.btnadiosgato);
        adiosgato.setOnClickListener(this);

        gato= findViewById(R.id.gato);

        btejexx = findViewById(R.id.btejex);
        btejexx.setOnClickListener(this);

        btejeyy = findViewById(R.id.btejey);
        btejeyy.setOnClickListener(this);

        btalphaa = findViewById(R.id.btalpha);
        btalphaa.setOnClickListener(this);

        btrotationn = findViewById(R.id.btrotation);
        btrotationn.setOnClickListener(this);

        btodoo = findViewById(R.id.bttodo);
        btodoo.setOnClickListener(this);

        btbuclee = findViewById(R.id.btbucle);
        btbuclee.setOnClickListener(this);

        btscalee = findViewById(R.id.btscale);
        btscalee.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        String cadenita= ((Button)v).getText().toString();
        if(cadenita.equals("eje X")){
            animatorx = ObjectAnimator.ofFloat(ivejexx,
                    "x",400f);

            animatorx.setDuration(animationduration);
            AnimatorSet animatorSetX = new AnimatorSet();
            animatorSetX.play(animatorx);
            animatorSetX.start();
        }
        else if(cadenita.equals("eje Y")){
            animatory = ObjectAnimator.ofFloat(ivejeyy,
                    "y",400f);

            animatory.setDuration(animationduration);
            AnimatorSet animatorSetY = new AnimatorSet();
            animatorSetY.play(animatory);
            animatorSetY.start();
        }
        else if(cadenita.equals("alpha")){
            animatoralpha = ObjectAnimator.ofFloat(ivalphaa,
                    View.ALPHA,1.0f,0.0f);

            animatoralpha.setDuration(animationduration);
            AnimatorSet animatorSetalpha = new AnimatorSet();
            animatorSetalpha.play(animatoralpha);
            animatorSetalpha.start();
        }
        else if(cadenita.equals("rotation")){
            animatorrotation = ObjectAnimator.ofFloat(ivrotationn,
                    "rotation",0f,360f);

            animatorrotation.setDuration(animationduration);
            AnimatorSet animatorSetrotation = new AnimatorSet();
            animatorSetrotation.play(animatorrotation);
            animatorSetrotation.start();
        }
        else if(cadenita.equals("todo")){
            animatoralpha = ObjectAnimator.ofFloat(ivtodoo,
                    View.ALPHA,1.0f,0.0f);
            animatoralpha.setDuration(animationduration);

            animatorx = ObjectAnimator.ofFloat(ivtodoo,
                    "x",500f);
            animatorx.setDuration(animationduration);

            animatorrotation = ObjectAnimator.ofFloat(ivtodoo,
                    "rotation",0f,360f);
            animatorrotation.setDuration(animationduration);

            AnimatorSet animatorSettodo = new AnimatorSet();
            animatorSettodo.playTogether(animatoralpha,animatorx,animatorrotation);
            animatorSettodo.start();
        }
        else if(cadenita.equals("buclecito")){
            animatorx = ObjectAnimator.ofFloat(ivbuclee,
                    "x",500f);

            animatorx.setDuration(animationduration);
            AnimatorSet animatorSetbucle = new AnimatorSet();
            animatorSetbucle.play(animatorx);
            animatorSetbucle.addListener(new AnimatorListenerAdapter() {
                @Override
                public void onAnimationEnd(Animator animation) {
                    animation.start();
                }
            });
            animatorSetbucle.start();
        }
        else if(cadenita.equals("escala")){
            Animation animationscale = AnimationUtils.loadAnimation(this,R.anim.escaladito);
            ivscalee.startAnimation(animationscale);
        }
        else if(cadenita.equals("Volver al menu")){
            Intent intentito;
            intentito = new Intent(this, MainActivity.class);
            startActivity(intentito);
        }
        else if(cadenita.equals("Adios huesuda")){
            animatorgator = ObjectAnimator.ofFloat(gato,
                    "rotation",0f,360f);
            animatorgator.setDuration(animationduration);

            animatorgatoa = ObjectAnimator.ofFloat(gato,
                    "alpha",1f,0f);
            animatorgatoa.setDuration(animationduration);

            AnimatorSet animatorSetambos = new AnimatorSet();
            animatorSetambos.playTogether(animatorgator, animatorgatoa);
            animatorSetambos.start();

        }
    }
}