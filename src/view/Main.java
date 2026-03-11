package view;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.FlowLayout;
import java.awt.BorderLayout;
import javax.swing.plaf.DimensionUIResource;

public class Main extends JFrame {
	public Main() {
		JFrame frame = new JFrame("Software");
		frame.setDefaultCloseOperation(EXIT_ON_CLOSE);
		frame.setSize(new DimensionUIResource(300, 300));
		frame.setLayout(new BorderLayout());
		frame.setLocationRelativeTo(null);
		
		JPanel paneltop = new JPanel();
		paneltop.setLayout(new FlowLayout());
		JLabel label = new JLabel();
		paneltop.add(label);
		
		JPanel panelBottom = new JPanel();
		panelBottom.setLayout(new FlowLayout());
		JButton button = new JButton("Hiển thị");
		button.addActionListener(e -> {label.setText("Hello World!");});
		panelBottom.add(button);
		
		frame.add(paneltop, BorderLayout.NORTH);
		frame.add(panelBottom, BorderLayout.SOUTH);
		
		frame.setVisible(true);
	}
	public static void main(String[] args) {
		new Main();
	}
}
