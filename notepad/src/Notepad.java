
/**
 * Notepad입니다.
 * <p>wisejia.com</p>
 * seoul, Korea
 * 2024-07-10 0.0.0 첫판을 만듬
 * 2024-07-11 0.1.0 서체 선택을 넣음 
 * 2026-05-27 0.1.9 업로드 
 * 
 * 참고한 코드 
 * 서체 선택 FontChooser = 
 * https://bhiggs.x10hosting.com/Courses/JavaProgramming/Swing/Dialogs/FontChooserDialog.htm
 * @author      poseidon
 * @since       1.0
 **/
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.InputEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.print.PrinterException;
import java.io.*;
import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.filechooser.FileNameExtensionFilter;

public class Notepad extends JFrame {
	private static final long serialVersionUID = 1L;
	Toolkit toolkit = Toolkit.getDefaultToolkit();
	JTextArea jTextArea = new JTextArea();
	String path = "";// 경로 자장하기
	final static String cancel = "작업을 취소했습니다.";
	JFileChooser fileChooser = new JFileChooser(System.getProperty("user.home") + "\\Desktop\\");
	Border empty = BorderFactory.createEmptyBorder(5, 5, 5, 5);// 여백주기
	JScrollPane jScrollPane = new JScrollPane(jTextArea);
	JPanel bottom = new JPanel();
	JLabel bottomField = new JLabel("아래 내역입니다");
	Font defaultFont = new Font("Serif", Font.PLAIN, 20);

	JMenuBar jMenuBar = new JMenuBar(); // 메뉴를 여기에 붙입니다.
	JMenu menuFile = new JMenu("파일");
	JMenu menuEdit = new JMenu("편집");
	JMenu menuView = new JMenu("보기");
	JMenu menuHelp = new JMenu("도움말");

	// JMenuItem newTeb = new JMenuItem("새 탭");
	JMenuItem newWindow = new JMenuItem("새 창");
	JMenuItem open = new JMenuItem("열기");
	JMenuItem save = new JMenuItem("저장");
	JMenuItem print = new JMenuItem("인쇄");
	JMenuItem closeWindow = new JMenuItem("닫기");
	JMenuItem selectAll = new JMenuItem("모두 선택");
	JMenuItem help = new JMenuItem("도움말");
	JMenuItem login = new JMenuItem("로그인");

	public Notepad() {
		super("제목없음"); // 부모 생성자
		setIconImage(toolkit.getImage("c:\\temp\\trident.png")); // 아이콘 변경하기
		setMenu();// 메뉴 조립하기

		this.add(jMenuBar, BorderLayout.NORTH);

		jTextArea.setBorder(empty);
		jTextArea.setFont(defaultFont);	// 서체 크기
		this.add(jScrollPane, BorderLayout.CENTER);

		bottom.add(bottomField);
		this.add(bottom, BorderLayout.SOUTH);

		this.setSize(1000, 600);
		this.setVisible(true);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);// 화면 중간에 배치
	}

	void setMenu() {
		// newTeb.setAccelerator(KeyStroke.getKeyStroke('T',InputEvent.CTRL_DOWN_MASK));
		// menuFile.add(newTeb);
		jMenuBar.setBorder(empty);
		newWindow.setAccelerator(KeyStroke.getKeyStroke('N', InputEvent.CTRL_DOWN_MASK));
		newWindow.addActionListener(eventNewWindow());
		menuFile.add(newWindow);

		open.setAccelerator(KeyStroke.getKeyStroke('O', InputEvent.CTRL_DOWN_MASK));
		open.addActionListener(eventOpenFile());
		menuFile.add(open);

		save.setAccelerator(KeyStroke.getKeyStroke('S', InputEvent.CTRL_DOWN_MASK));
		save.addActionListener(eventSave());
		menuFile.add(save);
		menuFile.addSeparator(); // 구분선 -----------------------
		 
		print.setAccelerator(KeyStroke.getKeyStroke('P', InputEvent.CTRL_DOWN_MASK));
		print.addActionListener(eventPrint());
		menuFile.add(print);
		closeWindow.setAccelerator(KeyStroke.getKeyStroke('X', InputEvent.CTRL_DOWN_MASK));
		closeWindow.addActionListener(eventExit());
		menuFile.add(closeWindow);

		JMenuItem font = new JMenuItem("서체");
		// font.setAccelerator(KeyStroke.getKeyStroke('F', InputEvent.CTRL_DOWN_MASK));
		font.addActionListener(eventFont());
		menuEdit.add(font);

		menuEdit.add(new JMenuItem("실행취소"));
		menuEdit.add(new JMenuItem("복사"));
		menuEdit.add(new JMenuItem("잘라내기"));
		menuEdit.add(new JMenuItem("붙여넣기"));
		menuEdit.addSeparator();// 구분선 넣기
		// menuEdit.add(new JMenuItem("찾기"));
		selectAll.setAccelerator(KeyStroke.getKeyStroke('A', InputEvent.CTRL_DOWN_MASK));
		menuEdit.add(selectAll);
		selectAll.addActionListener(eventSelectAll());
		// menuEdit.add(new JMenuItem("글꼴"));

		menuView.add(new JMenuItem("확대축소"));
		menuView.add(new JMenuItem("상태 표시줄"));
		menuView.add(new JMenuItem("자동 줄바꿈"));

		login.addActionListener(eventLogin());
		menuHelp.add(login);
		help.addActionListener(eventHelp());
		menuHelp.add(help);

		jMenuBar.add(menuFile);
		jMenuBar.add(menuEdit);
		jMenuBar.add(menuView);
		jMenuBar.add(menuHelp);
	}

	private ActionListener eventLogin() {
		ActionListener ac = new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				//JPanel login = new JPanel();
				JLabel loginTextL = new JLabel("login");
				loginTextL.setForeground(new Color(0, 0, 0));
				loginTextL.setBounds(50, 50, 50, 50);
				login.add(loginTextL);
				jScrollPane.removeAll();//jScrollPane에서 모든 컴포넌트 지우기
				jScrollPane.add(loginTextL);
				//jScrollPane.setBackground(Color.BLUE);
				revalidate();
				repaint();
			}
		};
		return ac;
	}

	private ActionListener eventPrint() {
		ActionListener ac = new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					jTextArea.print(null, null, true, null, null, false);
				} catch (PrinterException e1) {
					e1.printStackTrace();
				}
			}
		};
		return ac;
	}

	private ActionListener eventFont() {// font변경
		ActionListener ac = new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				Font font = FontChooser.showDialog(jTextArea, "서체를 선택하세요.");
				if (font != null) {// 서체 변경을 하지 않은 경우 방지용
					jTextArea.setFont(font);
					bottomField.setText("서체가 " + font.getFontName() + "으로 변경되었습니다.");
				}
			}
		};
		return ac;
	}

	private String readFile(File file) {
		StringBuilder sb = new StringBuilder();
		FileReader fr;
		try {
			fr = new FileReader(file);
			BufferedReader br = new BufferedReader(fr);
			String read = "";
			bottomField.setText("파일을 읽고 있습니다.");
			while ((read = br.readLine()) != null) {
				sb.append(read + System.lineSeparator());
			}
			br.close();
			fr.close();
			bottomField.setText(file.getName() + " 파일을 불러왔습니다.");
			this.setTitle(file.getName());
			path = file.getPath();// 경로 저장하기
		} catch (FileNotFoundException e) {
			// sb.append("파일이 없습니다. 다시 확인해주세요.");
			bottomField.setText("파일이 없습니다. 다시 확인해주세요.");
		} catch (IOException e) {
			// sb.append("파일을 읽을 수 없습니다");
			bottomField.setText("파일을 읽을 수 없습니다");
		}
		return sb.toString();
	}

	private void saveFile(File file) {
		try {
			FileWriter fw = new FileWriter(file);
			BufferedWriter bw = new BufferedWriter(fw);
			PrintWriter pw = new PrintWriter(bw);
			pw.write(jTextArea.getText());
			pw.flush();
			pw.close();
		} catch (IOException e) {
			bottomField.setText("파일을 저장하지 못했습니다.");
		}
		bottomField.setText("파일을 저장했습니다.");
		setTitle(file.getName());
	}

	public static void main(String[] args) {
		new Notepad();
	}

	private ActionListener eventNewWindow() {
		ActionListener al = new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				setTitle("제목없음");
				path = "";
				jTextArea.setText("");
				bottomField.setText("새로운 창으로 변경합니다.");
			}
		};
		return al;
	}

	private ActionListener eventOpenFile() {
		ActionListener al = new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				// 파일선택 : 윈도우의 경우 사용자 폴더의 desktop으로 연결하기
				fileChooser.setFileFilter(new FileNameExtensionFilter("TEXT FILES", "txt", "text")); // 파일 txt만
				fileChooser.showOpenDialog(jTextArea);
				File openFile = fileChooser.getSelectedFile();
				if (openFile != null) {
					String text = readFile(fileChooser.getSelectedFile());
					jTextArea.setText(text);
				} else {
					bottomField.setText(cancel);
				}
			}
		};
		return al;
	}// eventOpenFile()

	private ActionListener eventExit() {
		ActionListener ac = new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				dispose();// 프레임 닫기 : 여러 프레임이 떠 있을 경우 하나의 프레임만 닫기
			}
		};
		return ac;
	}// eventExit()

	private ActionListener eventHelp() {
		ActionListener ac = new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				JOptionPane.showMessageDialog(jTextArea,
						"Notepad 프로그램 0.1.9\n제작날짜 : 2024년 7월 10일\n" + "제작자 : poseidon\nemail : poseidon@kakao.com\n"
								+ "blog : blog.naver.com/wisejia\n기 타 : 서체 선택 기능은 다른 사람의 작품임",
						"정보", JOptionPane.INFORMATION_MESSAGE, new ImageIcon("c:\\temp\\trident.png"));
			}
		};
		return ac;
	}// eventHelp()

	private ActionListener eventSelectAll() {
		ActionListener ac = new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				jTextArea.selectAll();
				bottomField.setText("전체 선택");
			};
		};
		return ac;
	} // eventSelectAll()

	private ActionListener eventSave() {
		ActionListener ac = new ActionListener() {
			@SuppressWarnings("static-access")
			@Override
			public void actionPerformed(ActionEvent e) {
				// 파일저장
				if (path == "") {// 새로 저장하기
					fileChooser.setFileFilter(new FileNameExtensionFilter("TEXT FILES", "txt", "text")); // 파일 txt만
					if (fileChooser.showSaveDialog(Notepad.this) != fileChooser.CANCEL_OPTION) {
						File newFile = fileChooser.getSelectedFile();// 저장 위치 선택하기
						String newFileName = newFile.toString();
						if (!(newFileName.substring(newFileName.length() - 4, newFileName.length() - 3).equals("."))) {
							newFile = new File(newFileName + ".txt");// 파일명이 없으면 .txt붙여주기
						}
						bottomField.setText("새로운 파일을 저장합니다.");
						saveFile(newFile);// 파일저장하기
					} else { // 파일이 선택 안 됨.
						bottomField.setText(cancel);
					}

				} else { // 기존 파일에 저장하기
					File fileName = new File(path);
					saveFile(fileName);
				}
			};
		};
		return ac;
	}

	// 추가할 기능
	// keyPressed(KeyEvent e) 키가 눌렸을 때
	// keyReleased(KeyEvent e) 키가 때어졌을 때
	// keyTyped(KeyEvent e) 키가 때어졌을 때 (=keyReleased)
}

class FontChooser extends JComponent {
	private static final long serialVersionUID = 1L;

	public static void main(String[] args) {
		Font font = FontChooser.showDialog((Component) null, "Font");
		System.out.println("Font: " + font);
	}

	public static Font showDialog(Component parent, String title) {
		final FontChooser pane = new FontChooser();

		FontTracker ok = new FontTracker(pane);

		JDialog dialog = createDialog(parent, title, true, // modal
				pane, ok, null // No cancel listener
		);
		dialog.addWindowListener(new FontChooserDialog.Closer());
		dialog.addComponentListener(new FontChooserDialog.DisposeOnClose());

		dialog.setVisible(true);
		// Blocks until user dismisses dialog

		return ok.getSelectedFont();
	}

	public static JDialog createDialog(Component parent, String title, boolean modal, FontChooser chooserPane,
			ActionListener okListener, ActionListener cancelListener) {
		return new FontChooserDialog(parent, title, modal, chooserPane, okListener, cancelListener);
	}

	public FontChooser() {
		setLayout(new BorderLayout());

		PreviewPanel previewPane = new PreviewPanel();
		m_inputPane = new InputPanel(previewPane);
		// ListSelectionListener
		add(m_inputPane, BorderLayout.CENTER);
		add(previewPane, BorderLayout.SOUTH);
	}

	public Font getSelectedFont() {
		return m_inputPane.getSelectedFont();
	}

	/////// Private data /////
	private InputPanel m_inputPane;

	/////// Inner classes /////

	class InputPanel extends JPanel {
		private static final long serialVersionUID = 1L;

		public InputPanel(ListSelectionListener listener) {
			setLayout(new BorderLayout());

			// Font name
			Box nameBox = Box.createVerticalBox();
			nameBox.add(Box.createVerticalStrut(10));
			JLabel fontNameLabel = new JLabel("Font Name:");
			nameBox.add(fontNameLabel);
			if (listener != null) {
				m_fontNameList.addListSelectionListener(listener);
			}
			JScrollPane namePane = new JScrollPane(m_fontNameList);
			nameBox.add(namePane);
			nameBox.add(Box.createVerticalStrut(10));

			// Font style
			Box styleBox = Box.createVerticalBox();
			styleBox.add(Box.createVerticalStrut(10));
			JLabel fontStyleLabel = new JLabel("Font Style:");
			styleBox.add(fontStyleLabel);
			if (listener != null) {
				m_fontStyleList.addListSelectionListener(listener);
			}
			JScrollPane stylePane = new JScrollPane(m_fontStyleList);
			styleBox.add(stylePane);
			styleBox.add(Box.createVerticalStrut(10));

			// Font size
			Box sizeBox = Box.createVerticalBox();
			sizeBox.add(Box.createVerticalStrut(10));
			JLabel fontSizeLabel = new JLabel("Size:");
			sizeBox.add(fontSizeLabel);
			if (listener != null) {
				m_fontSizeList.addListSelectionListener(listener);
			}
			JScrollPane sizePane = new JScrollPane(m_fontSizeList);
			sizeBox.add(sizePane);
			sizeBox.add(Box.createVerticalStrut(10));

			Box mainBox = Box.createHorizontalBox();
			mainBox.add(Box.createHorizontalStrut(10));
			mainBox.add(nameBox);
			mainBox.add(Box.createHorizontalStrut(10));
			mainBox.add(styleBox);
			mainBox.add(Box.createHorizontalStrut(10));
			mainBox.add(sizeBox);
			mainBox.add(Box.createHorizontalStrut(10));
			add(mainBox, BorderLayout.CENTER);
		}

		public Font getSelectedFont() {
			return new Font(m_fontNameList.getFontName(), m_fontStyleList.getFontStyle(), m_fontSizeList.getFontSize());
		}

		//////////// Private data ///////////////
		private FontNameList m_fontNameList = new FontNameList();
		private FontStyleList m_fontStyleList = new FontStyleList();
		private FontSizeList m_fontSizeList = new FontSizeList();
	}

	class PreviewPanel extends JPanel implements ListSelectionListener {
		private static final long serialVersionUID = 1L;

		public PreviewPanel() {
			setLayout(new FlowLayout());

			Box box = Box.createVerticalBox();
			JLabel previewLabel = new JLabel("Preview:");
			box.add(previewLabel);
			m_text.setEditable(false);
			m_text.setBackground(Color.white);
			m_text.setForeground(Color.black);
			JScrollPane pane = new JScrollPane(m_text);
			pane.setPreferredSize(new Dimension(300, 80));
			box.add(pane);

			add(box);
		}

		public void valueChanged(ListSelectionEvent ev) {
			m_text.setFont(FontChooser.this.getSelectedFont());
		}

		/////// Private data ///////
		private JTextField m_text = new JTextField("바다의 파소 소리가 내 영혼을 차분하게 합니다.");
	}
}

class FontNameList extends JList<Object> {
	private static final long serialVersionUID = 1L;

	FontNameList() {
		super(m_fontNames);
		setSelectedIndex(0);
		setVisibleRowCount(5);
	}

	String getFontName() {
		String name = (String) getSelectedValue();
		return name;
	}

	////////// Private data /////////
	private static final String[] m_fontNames = GraphicsEnvironment.getLocalGraphicsEnvironment()
			.getAvailableFontFamilyNames();
}

class FontStyleList extends JList<Object> {
	private static final long serialVersionUID = 1L;

	FontStyleList() {
		super(m_fontStyles);
		setSelectedIndex(0);
		setVisibleRowCount(5);
	}

	int getFontStyle() {
		int style = 0;
		String name = (String) getSelectedValue();
		if (name.equals("Regular")) {
			style = Font.PLAIN;
		} else if (name.equals("Italic")) {
			style = Font.ITALIC;
		} else if (name.equals("Bold")) {
			style = Font.BOLD;
		} else {
			style = Font.BOLD + Font.ITALIC;
		}
		return style;
	}

	/////// Private data //////////
	private static final String[] m_fontStyles = { "Regular", "Italic", "Bold", "Bold Italic" };
}

class FontSizeList extends JList<Object> {

	private static final long serialVersionUID = 1L;

	FontSizeList() {
		super(m_fontSizes);
		setSelectedIndex(4); // Default to 14 point
		setVisibleRowCount(5);
	}

	int getFontSize() {
		int size = Integer.parseInt((String) getSelectedValue());
		return size;
	}

	////////// Private data /////////
	private static final String[] m_fontSizes = { "6", "8", "10", "12", "14", "16", "18", "20", "22", "24", "36", "72",
			"85", "92" };
}

class FontChooserDialog extends JDialog {
	private static final long serialVersionUID = 1L;
	/**
	 * Constructor: Creates an instance of a FontChooserDialog.
	 *
	 * @param component      the parent component of the dialog
	 * @param title          the dialog title (for the title bar)
	 * @param modal          whether the dialog is modal
	 * @param chooserPane    the FontChooser pane to be used
	 * @param okListener     an ActionListener that listens to the OK button
	 * @param cancelListener an ActionListener that listens to the cancel button
	 */
	public FontChooserDialog(Component component, String title, boolean modal, FontChooser chooserPane,
			ActionListener okListener, ActionListener cancelListener) {
		// Invoke JDialog's constructor, passing in the parent
		// component's frame.
		super(JOptionPane.getFrameForComponent(component), title, modal);
		m_chooserPane = chooserPane;

		// Set contents of dialog
		Container contentPane = getContentPane();
		contentPane.setLayout(new BorderLayout());
		contentPane.add(m_chooserPane, BorderLayout.CENTER);

		// Create lower button panel
		JPanel buttonPane = new JPanel();
		buttonPane.setLayout(new FlowLayout(FlowLayout.CENTER));

		// OK Button
		JButton okButton = new JButton("OK");
		getRootPane().setDefaultButton(okButton);
		okButton.setActionCommand("OK");
		if (okListener != null) {
			okButton.addActionListener(okListener);
		}
		okButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				setVisible(false); // just hide the dialog
			}
		});
		buttonPane.add(okButton);

		// Cancel button
		JButton cancelButton = new JButton("Cancel");
		cancelButton.setActionCommand("cancel");
		if (cancelListener != null) {
			cancelButton.addActionListener(cancelListener);
		}
		cancelButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				setVisible(false); // just hide the dialog
			}
		});
		buttonPane.add(cancelButton);

		contentPane.add(buttonPane, BorderLayout.SOUTH);

		pack();
		setLocationRelativeTo(component);
	}

	////////// Static nested classes ///////////
	static class Closer extends WindowAdapter {
		public void windowClosing(WindowEvent e) {
			Window w = e.getWindow();
			w.setVisible(false);
		}
	}

	static class DisposeOnClose extends ComponentAdapter {
		public void componentHidden(ComponentEvent e) {
			Window w = (Window) e.getComponent();
			w.dispose();
		}
	}

	///// Private data for FontChooserDialog ////
	private FontChooser m_chooserPane;
}

class FontTracker implements ActionListener {
	public FontTracker(FontChooser chooser) {
		m_chooser = chooser;
	}

	public void actionPerformed(ActionEvent e) {
		m_font = m_chooser.getSelectedFont();
	}

	public Font getSelectedFont() {
		return m_font;
	}

	///////// private data /////////
	private FontChooser m_chooser;
	private Font m_font;
}