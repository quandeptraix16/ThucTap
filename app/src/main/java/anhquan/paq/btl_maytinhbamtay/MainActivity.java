package anhquan.paq.btl_maytinhbamtay;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {
    private Button btn1,btn2,btn3,btn4,btn5,btn6,btn7,btn8,btn9,btn0,btnAc,btnDel,btnTru,btnCong,btnNhan,btnChia,btnBang,btnCham;
    private TextView txtKetqua,txtNhanso;

    private String number = null;
    double lastnumber = 0 , firstnumber = 0;
    boolean operator = false;

    boolean isEqual = false;
    boolean dot = true;
    boolean dol = true;

    String status = null;

    String history,result;


    String patter = "###,###.#####";
    DecimalFormat decimalFormat = new DecimalFormat(patter);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        AnhXa();


        btn0.setOnClickListener(view -> numberClick("0"));
        btn1.setOnClickListener(view -> numberClick("1"));
        btn2.setOnClickListener(view -> numberClick("2"));
        btn3.setOnClickListener(view -> numberClick("3"));
        btn4.setOnClickListener(view -> numberClick("4"));
        btn5.setOnClickListener(view -> numberClick("5"));
        btn6.setOnClickListener(view -> numberClick("6"));
        btn7.setOnClickListener(view -> numberClick("7"));
        btn8.setOnClickListener(view -> numberClick("8"));
        btn9.setOnClickListener(view -> numberClick("9"));

        btnCong.setOnClickListener(view ->{

            if(isEqual){
                history =txtKetqua.getText().toString();
                result = txtNhanso.getText().toString();
                txtKetqua.setText(history+"+");
            }else{
                history =txtKetqua.getText().toString();
                result = txtNhanso.getText().toString();
                txtKetqua.setText(history+result + "+");
            }

            if(operator){
                if(status == "nhan"){
                    PhepNhan();
                }else{
                    if(status == "chia"){
                       PhepChia();
                    }else{
                        if(status == "tru"){
                            PhepTru();
                        }else{
                            PhepCong();
                        }
                    }
                }
            }
            operator=false;
            number=null;
            status="cong";
            isEqual =false;
            dot = true;
        });
        btnTru.setOnClickListener(view ->{

            if(isEqual){
                history =txtKetqua.getText().toString();
                result = txtNhanso.getText().toString();
                txtKetqua.setText(history+"-");
            }else{
                history =txtKetqua.getText().toString();
                result = txtNhanso.getText().toString();
                txtKetqua.setText(history+result + "-");
            }

            if(operator){
                if(status == "nhan"){
                    PhepNhan();
                }else{
                    if(status == "chia"){
                        PhepChia();
                    }else{
                        if(status == "cong"){
                            PhepCong();
                        }else{
                            PhepTru();
                        }
                    }
                }
            }
            operator=false;
            number=null;
            status="tru";
            isEqual = false;
            dot = true;
        });
        btnNhan.setOnClickListener(view ->{

            if(isEqual){
                history =txtKetqua.getText().toString();
                result = txtNhanso.getText().toString();
                txtKetqua.setText(history+"*");
            }else{
                history =txtKetqua.getText().toString();
                result = txtNhanso.getText().toString();
                txtKetqua.setText(history+result + "*");
            }

            if(operator){
                if(status == "chia"){
                    PhepChia();
                }else{
                    if(status == "cong"){
                        PhepCong();
                    }else{
                        if(status == "tru"){
                            PhepTru();
                        }else{
                            PhepNhan();
                        }
                    }
                }
            }
            operator=false;
            number=null;
            status="nhan";
            isEqual=false;
            dot = true;
        });
        btnChia.setOnClickListener(view ->{

            if(isEqual){
                history =txtKetqua.getText().toString();
                result = txtNhanso.getText().toString();
                txtKetqua.setText(history+"/");
            }else{
                history =txtKetqua.getText().toString();
                result = txtNhanso.getText().toString();
                txtKetqua.setText(history+result + "/");
            }

            if(operator){
                if(status == "nhan"){
                    PhepNhan();
                }else{
                    if(status == "tru"){
                        PhepTru();
                    }else{
                        if(status == "cong"){
                            PhepCong();
                        }else{
                            PhepChia();
                        }
                    }
                }
            }
            operator=false;
            number=null;
            status="chia";
            isEqual = false;
            dot = true;
        });
        btnBang.setOnClickListener(view ->{

            history =txtKetqua.getText().toString();
            result = txtNhanso.getText().toString();

            txtKetqua.setText(history+result);

            if(operator){
                if(status == "tru"){
                    PhepTru();
                }else{
                    if(status == "nhan"){
                        PhepNhan();
                    }else{
                        if(status == "cong"){
                            PhepCong();
                        }else
                            if(status == "chia") {
                                PhepChia();
                            }else{
                                firstnumber = Double.parseDouble(txtNhanso.getText().toString());

                            }
                    }
                }
            }
            operator=false;
            isEqual =true;
            dot = false;

        });
        btnAc.setOnClickListener(view ->{
            number = null;
            operator = false;
            txtNhanso.setText("0");
            txtKetqua.setText("");
            firstnumber=0;
            lastnumber = 0;
            dot = true;
            dol = true;
        });
        btnDel.setOnClickListener(view ->{
            if(dol){
                txtNhanso.setText("0");
            }else {
                number = number.substring(0, number.length() - 1);
                if(number.length()==0){
                    btnDel.setClickable(false);
                }else{
                    if(number.contains(".")){
                        dot = false;
                    }else{
                        dot = true;
                    }
                }
            }
            txtNhanso.setText(number);
        });
        btnCham.setOnClickListener(view ->{

            if(dot){
                if(number==null){
                    number="0.";
                }else{
                    number=number+".";
                }
            }
            dot =false;
            txtNhanso.setText(number);
        });
    }

    private void AnhXa() {

        btn0    = (Button) findViewById(R.id.bt0);
        btn1    = (Button) findViewById(R.id.bt1);
        btn2    = (Button) findViewById(R.id.bt2);
        btn3    = (Button) findViewById(R.id.bt3);
        btn4    = (Button) findViewById(R.id.bt4);
        btn5    = (Button) findViewById(R.id.bt5);
        btn6    = (Button) findViewById(R.id.bt6);
        btn7    = (Button) findViewById(R.id.bt7);
        btn8    = (Button) findViewById(R.id.bt8);
        btn9    = (Button) findViewById(R.id.bt9);
        btnAc   = (Button) findViewById(R.id.btAC);
        btnDel  = (Button) findViewById(R.id.btDEL);
        btnCong = (Button) findViewById(R.id.btCong);
        btnTru  = (Button) findViewById(R.id.btTru);
        btnNhan = (Button) findViewById(R.id.btNhan);
        btnBang = (Button) findViewById(R.id.btBang);
        btnCham = (Button) findViewById(R.id.btCham);
        btnChia = (Button) findViewById(R.id.btChia);
        txtNhanso = (TextView) findViewById(R.id.textNhapSo);
        txtKetqua = (TextView) findViewById(R.id.textKetQua);
    }

    public void numberClick(String view){
        if(number== null){
            number = view;
        }else{
            number = number + view;
        }
        txtNhanso.setText(number);
        operator = true;
        dol = false;
        btnDel.setClickable(true);
    }

    public void PhepTru(){
        if(firstnumber == 0){
            firstnumber = Double.parseDouble(txtNhanso.getText().toString());

        }else{
            lastnumber = Double.parseDouble(txtNhanso.getText().toString());
            firstnumber = firstnumber -  lastnumber ;
        }
        txtNhanso.setText(decimalFormat.format(firstnumber));
    }

    public void PhepCong(){
        lastnumber = Double.parseDouble(txtNhanso.getText().toString());
        firstnumber = firstnumber + lastnumber ;
        txtNhanso.setText(decimalFormat.format(firstnumber));
    }

    public void PhepNhan(){
        if(firstnumber == 0){
            firstnumber =1;
        }
        lastnumber = Double.parseDouble(txtNhanso.getText().toString());
        firstnumber = firstnumber*lastnumber;
        txtNhanso.setText(decimalFormat.format(firstnumber));
    }

    public void PhepChia(){
        if(firstnumber == 0){
            lastnumber=Double.parseDouble(txtNhanso.getText().toString());
            firstnumber=lastnumber;
        }else{
            lastnumber =Double.parseDouble(txtNhanso.getText().toString());
            firstnumber=firstnumber/lastnumber;
        }
        txtNhanso.setText(decimalFormat.format(firstnumber));
    }
}