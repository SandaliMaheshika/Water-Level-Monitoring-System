import javax.swing.*;
import javax.swing.event.*;
import java.awt.*;

class DisplayFram extends JFrame{
	private JLabel displayLabel;
	
	DisplayFram(){
		setSize(300,300);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setTitle("Display"); 
		setLayout(new FlowLayout(FlowLayout.CENTER));
		
		this.displayLabel = new JLabel("Water Level");
		this.displayLabel.setFont(new Font("",Font.BOLD,20));
		add(displayLabel);
		
  		setVisible(true);
	}
	
	public void DisplayLabelValue(int waterlevel){
		this.displayLabel.setText(Integer.toString(waterlevel));
	}
}

class DisplaySMS extends JFrame{
	private JLabel dispalySMS;
	
	DisplaySMS(){
		setSize(300,300);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		setTitle("Alarm");
		setLayout(new FlowLayout(FlowLayout.CENTER));
		
		this.dispalySMS = new JLabel("Alarm  ");
		this.dispalySMS.setFont(new Font("",Font.BOLD,20));
		add(dispalySMS);
		
		setVisible(true);
	}
	public void DisplaySMSvalue(int waterlevel){
		if(waterlevel >= 50){
			JOptionPane.showMessageDialog(this,"Alarm ON");
		}else{
			JOptionPane.showMessageDialog(this,"AlarmOFF");
		}	
	}
}

class DisplaySplitter extends JFrame{
	private JLabel displaysplitter;
	
	DisplaySplitter(){
		setSize(300,300);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setTitle("Splitter");
		setLayout(new FlowLayout(FlowLayout.CENTER));
		
		this.displaysplitter = new JLabel("Splitter");
		this.displaysplitter.setFont(new Font("",Font.BOLD,20));
		add(displaysplitter);
		
		setVisible(true);
	}
	
	public void DisplaySplitterValue(int waterlevel){
		if(waterlevel >= 75){
			JOptionPane.showMessageDialog(this,"Splitter ON");
		}else{
			JOptionPane.showMessageDialog(this,"Splitter OFF");
		}
	}
}

class waterTankFrame extends JFrame{
	private JSlider waterLevelSlider;
	private WaterTankController watertankController;
	
	waterTankFrame(WaterTankController watertankController){
		this.watertankController = watertankController;
		
		setSize(300,300);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		setTitle("Water Tank");
		setLayout(new FlowLayout(FlowLayout.CENTER));
		
		this.waterLevelSlider = new JSlider(JSlider.HORIZONTAL,0,100,0);
		
		this.waterLevelSlider.setMajorTickSpacing(10);
		this.waterLevelSlider.setPaintTicks(true);
		this.waterLevelSlider.setPaintLabels(true);
		
		this.waterLevelSlider.addChangeListener(new ChangeListener(){
			public void stateChanged(ChangeEvent event){
				 if(!waterLevelSlider.getValueIsAdjusting()){
					int waterlevel = waterLevelSlider.getValue();
					watertankController.WaterLevelDisplay(waterlevel);
				 }
			}
		});
		
		add(waterLevelSlider);
		setVisible(true);
	}
}

class WaterTankController{
	private DisplayFram displayLabel;
	private DisplaySMS dispalySMS;
	private waterTankFrame displayWaterTank;
	private DisplaySplitter displaysplitter;
	
	private int waterlevel = 0;
	
	public void setDisplay(DisplayFram displayLabel){
		this.displayLabel = displayLabel;
	}
	
	public void setDisplaySMS(DisplaySMS dispalySMS){
		this.dispalySMS = dispalySMS;
	}
	
	public void setDisplaySplitter(DisplaySplitter displaysplitter){
		this.displaysplitter = displaysplitter;
	}
	
	public void waterlevelsplitter(int waterlevel){
		displaysplitter.DisplaySplitterValue(waterlevel);
	}
	
	public void waterlevelSMS(int waterlevel){
		dispalySMS.DisplaySMSvalue(waterlevel);
	}
	
	public void WaterLevelDisplay(int waterlevel){
		if(this.waterlevel != waterlevel){
			this.waterlevel = waterlevel;
		
			this.displayLabel.DisplayLabelValue(waterlevel);
			this.dispalySMS.DisplaySMSvalue(waterlevel);
			this.displaysplitter.DisplaySplitterValue(waterlevel);
		}
	}
}

class Demo{
	public static void main(String args[]){
		WaterTankController controller = new WaterTankController();
			
			controller.setDisplay(new DisplayFram());
			controller.setDisplaySMS(new DisplaySMS());
			controller.setDisplaySplitter(new DisplaySplitter());
			 
			waterTankFrame f1 = new waterTankFrame(controller);
	}
}













