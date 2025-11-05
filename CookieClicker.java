import javax.swing.*;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.*;



@SuppressWarnings("serial")
public class CookieClicker extends JFrame {
	
	// Establishing variables
	private int cookies = 0;
	private int cookiesPerClick = 1;
	private int cookiesPerSecond = 0;
	private int upgradeLevel = 0;
	
	// Components
	private JLabel cookieCountLabel;
	private JButton cookieButton;
	private JLabel perSecondlabel;
	private JButton upgradeButton;
	private JButton autoClickerButton;
	
	public CookieClicker() {
		
		// Frame Setup
		setTitle("Cookie Clicker (From wish.com)");
		setSize(500, 500);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLayout(new FlowLayout());
		
		
		// Cookie count display
		cookieCountLabel = new JLabel("Cookies: 0");
		cookieCountLabel.setFont(new Font("Arial", Font.BOLD, 24));
		
		perSecondlabel = new JLabel("Per Second: 0");
		perSecondlabel.setFont(new Font("Arial", Font.BOLD, 24));
		
		// Main Cookie Button
		cookieButton = new JButton("\uF36A" +  "Click the cookie!");
		cookieButton.setFont(new Font("Arial", Font.PLAIN, 20));
		cookieButton.setPreferredSize(new Dimension(300,50));
		
		// Upgrade Buttons
		upgradeButton = new JButton("Upgrade Click (Cost: 10 cookies)");
		autoClickerButton = new JButton("Buy Auto-Clicker (Cost: 50 cookies");
		
		// Add action Listeners
		cookieButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				clickCookie();
			}
		});
		
		upgradeButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				upgradeClick();
			}
		});
		autoClickerButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				buyAutoClicker();
			}
		});
		
		
		// Adding components to the frame
		
		add (cookieCountLabel);
		add (cookieButton);
		add (new JLabel(" ")); // This is just a spacer
		add (perSecondlabel);
		add (upgradeButton);
		add (autoClickerButton);
		
		// Start auto-clicer timer
		startAutoClicker();
		setVisible(true);
		
		
	}
	
	// Click the cookie
	private void clickCookie() {
		cookies += cookiesPerClick;
		updateDisplay();
	}
	
	// Upgrade the click power
	private void upgradeClick() {
		int cost = 10 + (upgradeLevel * 5);
		
		if (cookies >= cost) {
			cookies -= cost;
			cookiesPerClick++;
			upgradeLevel++;
			upgradeButton.setText("Upgrade Click(Cost: " + (10 + (upgradeLevel * 5)) + " cookies)");
			updateDisplay();
		}
		else {
			JOptionPane.showMessageDialog(this, "Not enough cookies!");
		}
	}
	// Buy the auto-clicker
	private void buyAutoClicker() {
		int cost = 50;
		int numUpgrades = 0;
		
		if (cookies >= cost) {
			cookies -= cost;
			cookiesPerSecond++;
			numUpgrades++;
			cost = cost * numUpgrades;
			perSecondlabel.setText("Per second: " + cookiesPerSecond);
			autoClickerButton.setText("Buy Auto-Clicker (Cost: " + (cost + cookiesPerSecond * 25) + " cookies)");
			updateDisplay();
		}
		else {
			JOptionPane.showMessageDialog(this,  "Not enought cookies!");
		}
	}
	// Update display
	private void updateDisplay() {
		
		cookieCountLabel.setText("Cookies: " + cookies);
	}
	
	// Auto-clicker runs every second
	private void startAutoClicker() {
		Timer timer = new Timer(1000, new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				cookies += cookiesPerSecond;
				updateDisplay();
			}
		});
		timer.start();
	}

	
	public static void main(String[] args) {
		
		new CookieClicker();
		
		// These are all of the basics for creating a window
		// frame.setSize(420,420);
		// frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		// frame.setVisible(true);
		
	}

}
