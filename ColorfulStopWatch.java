import java.awt.*;
import java.awt.event.*;

public class ColorfulStopWatch extends Frame implements ActionListener, Runnable {

    Label timeLabel;
    Button startBtn, stopBtn, resetBtn;

    Thread t;
    boolean running = false;

    int hours = 0, minutes = 0, seconds = 0;
    Color[] colors = { Color.red, Color.blue, Color.green, Color.orange, Color.magenta, Color.cyan };
    int colorIndex = 0;

    public ColorfulStopWatch() {

        setTitle("Colorful Stopwatch - AWT");
        setSize(400, 300);
        setLayout(null);
        setBackground(new Color(240, 240, 255)); 

       
        Dimension d = Toolkit.getDefaultToolkit().getScreenSize();
        setLocation((d.width - getWidth()) / 2, (d.height - getHeight()) / 2);


        
        timeLabel = new Label("00:00:00", Label.CENTER);
        timeLabel.setFont(new Font("Verdana", Font.BOLD, 40));
        timeLabel.setBounds(50, 70, 300, 50);
        timeLabel.setBackground(new Color(255, 250, 200));
        timeLabel.setForeground(colors[colorIndex]);

        
        startBtn = new Button("Start");
        stopBtn = new Button("Stop");
        resetBtn = new Button("Reset");

        startBtn.setBounds(50, 170, 80, 35);
        stopBtn.setBounds(160, 170, 80, 35);
        resetBtn.setBounds(270, 170, 80, 35);

        startBtn.setBackground(new Color(120, 255, 120)); // Green
        stopBtn.setBackground(new Color(255, 120, 120)); //Red
        resetBtn.setBackground(new Color(255, 210, 120)); //Orange

        startBtn.addActionListener(this);
        stopBtn.addActionListener(this);
        resetBtn.addActionListener(this);

        add(timeLabel);
        add(startBtn);
        add(stopBtn);
        add(resetBtn);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) { System.exit(0); }
        });

        setVisible(true);
    }

  
    @Override
    public void run() {
        try {
            while (running) {
                Thread.sleep(1000);

                seconds++;
                if (seconds == 60) { seconds = 0; minutes++; }
                if (minutes == 60) { minutes = 0; hours++; }

             
                colorIndex = (colorIndex + 1) % colors.length;
                timeLabel.setForeground(colors[colorIndex]);

                timeLabel.setText(String.format("%02d:%02d:%02d", hours, minutes, seconds));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    
    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == startBtn) {
            if (!running) {
                running = true;
                t = new Thread(this);
                t.start();
            }
        }

        if (e.getSource() == stopBtn) {
            running = false;
        }

        if (e.getSource() == resetBtn) {
            running = false;
            hours = minutes = seconds = 0;
            timeLabel.setText("00:00:00");
            timeLabel.setForeground(Color.black);
        }
    }

    public static void main(String[] args) {
        new ColorfulStopWatch();
    }
}
