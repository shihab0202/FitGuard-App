package com.tuhin.fitgaurdapp;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.fragment.app.Fragment;


public class BMIFragment extends Fragment {

    EditText weight;
    EditText fit;
    EditText inch;
    Button button;
    TextView display;



    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

       View View =  inflater.inflate(R.layout.fragment_b_m_i, container, false);

        weight=View.findViewById(R.id.weight);
        fit=View.findViewById(R.id.fit);
        inch=View.findViewById(R.id.inch);
        button=View.findViewById(R.id.button);
        display=View.findViewById(R.id.display);



        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {


                String w=weight.getText().toString();
                String f=fit.getText().toString();
                String i=inch.getText().toString();

                if(w.length()>0 && f.length()>0 && i.length()>0)
                {

                    double Wei,bmi,Fit,In,hi;


                    Wei=Double.parseDouble(w);
                    Fit = Double.parseDouble(f);
                    Fit = Fit * 0.3048;
                    In=Double.parseDouble(i);
                    In = In * 0.0254;

                    hi=Fit+In;

                    bmi=Wei/(hi*hi);


                    if(bmi>24.9)
                    {

                        display.setText("\t\tBMI = " + bmi + "\n\n \t\t\t\tOverweight \n\n\uD83D\uDD3A Harms of High BMI (Overweight):\n" +
                                "\t\t* Type 2 Diabetes\n" +
                                "\t\tHigh Blood Pressure\n" +
                                "\t\tHeart Disease and Stroke\n" +
                                "\t\tPain in Knees and Lower Back\n" +
                                "\t\tBreathing Difficulty (During Sleep)\n" +
                                "\t\tIncreased Risk of Certain Cancers\n\n" +

                                "\uD83C\uDF4E What Should You Do to Control BMI?\n\n" +

                                "✅ Healthy Habits:\n" +
                                "\t\tDaily Exercise (30 minutes of walking/running)\n" +
                                "\t\tEat Balanced Meals\n" +
                                "\t\tDrink Enough Water\n" +
                                "\t\tAdequate Sleep (6–8 hours)\n\n" +

                                "✅ Foods to Include:\n" +
                                "\t\tVegetables and Fruits\n" +
                                "\t\tLow-fat / Low-oil Foods\n" +
                                "\t\tMilk and Lentils\n" +
                                "\t\tNuts, Chia Seeds, Oats, etc.\n\n" +

                                "❌ Avoid These:\n" +
                                "\t\tFried and Greasy Foods\n" +
                                "\t\tFast Food (Pizza, Burger)\n" +
                                "\t\tSweets and Soft Drinks\n" +
                                "\t\tLate-night Eating");

                    }
                    else if(bmi<18.5)
                    {
                        display.setText("\t\tBMI = " + bmi + "\n\n \t\t\t\tUnderweight \n\n\uD83D\uDD3B Harms of Low BMI (Underweight):\n" +
                                "\t\tWeakness, Dizziness\n" +
                                "\t\tLower Immunity\n" +
                                "\t\tWeak Bones (Osteoporosis)\n" +
                                "\t\tProblems with Fertility\n" +
                                "\t\tWeak Skin, Hair, and Nails\n\n" +

                                "\uD83C\uDF4E What Should You Do to Control BMI?\n\n" +

                                "✅ Healthy Habits:\n" +
                                "\t\tDaily Exercise (30 minutes of walking/running)\n" +
                                "\t\tEat Balanced Meals\n" +
                                "\t\tDrink Enough Water\n" +
                                "\t\tAdequate Sleep (6–8 hours)\n\n" +

                                "✅ Foods to Include:\n" +
                                "\t\tVegetables and Fruits\n" +
                                "\t\tLow-fat / Low-oil Foods\n" +
                                "\t\tMilk and Lentils\n" +
                                "\t\tNuts, Chia Seeds, Oats, etc.\n\n" +

                                "❌ Avoid These:\n" +
                                "\t\tFried and Greasy Foods\n" +
                                "\t\tFast Food (Pizza, Burger)\n" +
                                "\t\tSweets and Soft Drinks\n" +
                                "\t\tLate-night Eating");

                    }
                    else {

                        display.setText("\t\tBMI = " + bmi + "\n\n\t\t\t\tNormal Weight\t\nLow Risk (Healthy Range)");


                    }
                }

                else{
                    display.setText("Please input all fields");
                    //  fit.setError("Enter valid digit");
                    // inch.setError("Enter valid digit");
                }




            }
        });


        return View;
    }
}