/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ac.za.tut.example;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import za.ac.aop.Car;
import za.ac.aop.CarManager;
//import za.ac.tut.example.Car;
//import za.ac.tut.example.CarManager;

/**
 *
 * @author Rele
 */
public class CarGUI extends JFrame {
    private JPanel ui;
    
    private JPanel pnlData;
    
    private JLabel lblName, lblModel, lblResult;
    private JTextField tfBrandName, tfYearModel;
    
    private JTextArea carOutput;
    
    private JButton btnAdd, btnDisplay, btnSearch;
    
    private CarManager cm;
    
    public CarGUI(){
        setTitle("Car Management System");
        setSize(430, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        ui = new JPanel(new BorderLayout());
        ui.setBackground(Color.RED);
        
        pnlData = new JPanel(new GridLayout(4, 0, 0, 5));
        pnlData.setBorder(javax.swing.BorderFactory.createTitledBorder("Add a car"));
        
        lblName = new JLabel("Car Brand Name: ");
        lblModel = new JLabel("Car Year Model:   ");
        lblResult = new JLabel("Output of adding here....");
        tfBrandName = new JTextField(20);
        tfYearModel = new JTextField(4);
        btnAdd = new JButton("Add a Car");
        btnAdd.addActionListener(new BtnAddClickListener());
        
        btnDisplay = new JButton("Display Cars");
        btnDisplay.addActionListener(new BtnDisplayClickListener());
        
        btnSearch = new JButton("Search Car");
        btnSearch.addActionListener(new BtnSearchClickListener());
        
        JPanel ciPnl = new JPanel(new FlowLayout(FlowLayout.LEFT));
        ciPnl.add(lblName); ciPnl.add(tfBrandName);
        pnlData.add(ciPnl);
        
        ciPnl = new JPanel(new FlowLayout(FlowLayout.LEFT));
        ciPnl.add(lblModel); ciPnl.add(tfYearModel);
        pnlData.add(ciPnl);
        
        ciPnl = new JPanel(new FlowLayout(FlowLayout.CENTER));
        ciPnl.add(btnAdd); 
        pnlData.add(ciPnl);
        
        ciPnl = new JPanel(new FlowLayout(FlowLayout.CENTER));
        ciPnl.add(lblResult); 
        pnlData.add(ciPnl);
        
        ui.add(pnlData, BorderLayout.NORTH);
        
        pnlData = new JPanel(new GridLayout(1,0));
        pnlData.setBorder(javax.swing.BorderFactory.createTitledBorder("Search a car"));
        
        carOutput = new JTextArea(155, 35);
        carOutput.setText("Cars in Dealership\n==================");
        
        ciPnl = new JPanel(new FlowLayout(FlowLayout.CENTER));
        ciPnl.add(carOutput);
        pnlData.add(ciPnl);
        
        ciPnl = new JPanel(new FlowLayout(FlowLayout.CENTER));
        ciPnl.add(btnDisplay); ciPnl.add(btnSearch);
        
        ui.add(pnlData, BorderLayout.CENTER);
        ui.add(ciPnl, BorderLayout.SOUTH);
        
        add(ui);
        
        setVisible(true);
        
        cm = new CarManager("MDAU's SELL CARS");
        
    }
    
    public static void main(String[] args){
        SwingUtilities.invokeLater(CarGUI::new);
    }

    private class BtnAddClickListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            
            String brandName=tfBrandName.getText();
            String model=tfYearModel.getText();
            
             if (brandName.isEmpty() || model.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please enter both brand name and year model");
            return;
        }
            
            try {
            int year = Integer.parseInt(model);

            Car car = new Car();
            car.setBrandName(brandName);
            car.setYearModel(year);

            cm.addCar(car);

            lblResult.setText("Added: " + brandName + " " + year);
            JOptionPane.showMessageDialog(null, "Car added = " + cm.getCars().size());

            tfBrandName.setText("");
            tfYearModel.setText("");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Year model must be a number, e.g. 2010");
        }
            
            
          
            
        }
    }
    
    private class BtnDisplayClickListener implements ActionListener{

        @Override
        public void actionPerformed(ActionEvent e) {
            
            ArrayList<Car> cars=cm.getCars();
            
            String output="";
            for(Car c: cars)
            {
                output+=c.getBrandName()+"\t"+c.getYearModel()+"\n";
            }
            
         carOutput.setText(output);
            
    }
    }
    
    private class BtnSearchClickListener implements ActionListener{

        @Override
        public void actionPerformed(ActionEvent e) {
            
		String name=tfBrandName.getText().trim();
                String yearModel=tfYearModel.getText().trim();
                
                if(name.isEmpty() || yearModel.isEmpty())
                {
                    JOptionPane.showMessageDialog(null, "enter a brand name or year model");
                    
                    return;
                
                }
                 try {
            int yrModel = Integer.parseInt(yearModel);

            Car found = cm.searchCar(name, yrModel);

            if (found == null) {
                carOutput.setText("No match found");
            } else {
                carOutput.setText("Found: " + found.getBrandName() + " " + found.getYearModel());
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Year model must be a number, e.g. 2010");
        }
              
        }
        
    }
    }
