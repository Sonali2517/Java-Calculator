package com.sonali;
import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
public class p3 implements ActionListener{
JFrame f;
JLabel l,l1,l2;
JTextField t,t1;
JButton a,s,m,d;
p3()
{
	f=new JFrame("simple calculator");
	f.setSize(800,800);
	f.setLocation(100,100);
	f.setLayout(null);
	f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	l=new JLabel("enter 1st number");
	l.setBounds(50,50,200,40);
	f.add(l);
	t=new JTextField();
	t.setBounds(50,100,200,40);
	f.add(t);
	l1=new JLabel("enter 2nd number");
	l1.setBounds(50,150,200,40);
	f.add(l1);
	t1=new JTextField();
	t1.setBounds(50,200,200,40);
	f.add(t1);
	a=new JButton("add");
	a.setBounds(50,250,50,40);
	a.addActionListener(this);
	f.add(a);
	s=new JButton("sub");
	s.setBounds(150,250,50,40);
	s.addActionListener(this);
	f.add(s);
	m=new JButton("mul");
	m.setBounds(250,250,50,40);
	m.addActionListener(this);
	f.add(m);
	d=new JButton("div");
	d.setBounds(300,250,50,40);
	d.addActionListener(this);
	f.add(d);
	l2=new JLabel();
	l2.setBounds(50,300,100,40);
	f.add(l2);
	f.setVisible(true);
}
public void actionPerformed(ActionEvent ae)
{
	String n=t.getText();
	String n1=t1.getText();
	try {
	int na	=Integer.parseInt(n);
	int na1	=Integer.parseInt(n1);
	if(ae.getSource()==a)
	{
		int result=na+na1;
		l2.setText(" "+result);
	}
	else if(ae.getSource()==s)
	{
		int result=na-na1;
		l2.setText(" "+result);
	}
	else if(ae.getSource()==m)
	{
		int result=na*na1;
		l2.setText(" "+result);
	}
	else if(ae.getSource()==d)
	{
		int result=na/na1;
		l2.setText(" "+result);
	}
	}
	catch(NumberFormatException ne)
	{
		System.out.println(ne);
	}
	
}


	public static void main(String[] args) {
		new p3();// TODO Auto-generated method stub

	}

}
