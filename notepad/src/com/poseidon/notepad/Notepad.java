package com.poseidon.notepad;

/**
 * Notepad입니다.
 * <p>wisejia.com</p>
 * seoul, Korea
 * 2024-07-10 첫판을 만듬
 * 2024-07-11 서체 선택을 넣음 
 * 2025-01-13 파일 분리
 * 2026-05-27 깃허브 올리기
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
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.print.PrinterException;
import java.io.*;
import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.filechooser.FileNameExtensionFilter;

public class Notepad extends JFrame {
	private static final long serialVersionUID = 1L;
	Toolkit toolkit = Toolkit.getDefaultToolkit();
	JTextArea jTextArea = new JTextArea();
	String path = "";// 경로 자장하기
	static int countLine = 0;// 현 화면에 호출된 줄 수
	Font defaultFont = new Font("맑은 고딕", Font.PLAIN, 20);
	final static String cancel = "작업을 취소했습니다.";
	JFileChooser fileChooser = new JFileChooser(System.getProperty("user.home") + "\\Desktop\\");
	Border empty = BorderFactory.createEmptyBorder(5, 5, 5, 5);// 여백주기
	JScrollPane jScrollPane = new JScrollPane(jTextArea);
	JPanel bottom = new JPanel();
	JLabel bottomField = new JLabel("Notepad를 시작합니다.");
	JLabel bottomInfo = new JLabel("줄 1, 열 0, 글자수 0");
	JLabel bottomFontInfo = new JLabel(defaultFont.getFontName() + " / " + defaultFont.getSize());

	JMenuBar jMenuBar = new JMenuBar();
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
		jTextArea.setFont(defaultFont); // 서체 크기
		// keyTyped(KeyEvent e) 키가 때어졌을 때 (=keyReleased)
		jTextArea.addKeyListener(eventJTextAreaKeyTyped());// 글자 수 라인수 얻는 이벤트 만들기
		jScrollPane = new JScrollPane(jTextArea);
		this.add(jScrollPane, BorderLayout.CENTER);

		this.add(bottom, BorderLayout.SOUTH);
		bottom.setBorder(empty);
		bottom.setLayout(new GridLayout(1, 3));// 화면 하단을 5개로 나눔
		bottom.add(bottomInfo);
		bottom.add(bottomFontInfo);
		bottomField.setHorizontalAlignment(JLabel.RIGHT);
		bottom.add(bottomField);
		this.add(bottom, BorderLayout.SOUTH);

		this.setLocationRelativeTo(null);//화면 중앙에
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setSize(1000, 600);
		this.setVisible(true);
	}

	private KeyListener eventJTextAreaKeyTyped() {// jTextArea에 입력된 글자수, 라인수 검사
		KeyListener kl = new KeyListener() {
			@Override
			public void keyTyped(KeyEvent e) {
				bottomInfo.setText("줄 " + jTextArea.getLineCount() + 
						", 열 " + jTextArea.getRows() + 
						", 글자수 "	+ jTextArea.getText().length());// 왜 열 수를 안 가져오지
			}
			@Override
			public void keyReleased(KeyEvent e) {}

			@Override
			public void keyPressed(KeyEvent e) {}
		};
		return kl;
	}

	void setMenu() {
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
		font.addActionListener(eventFont());
		menuEdit.add(font);

		menuEdit.add(new JMenuItem("실행취소"));
		menuEdit.add(new JMenuItem("복사"));
		menuEdit.add(new JMenuItem("잘라내기"));
		menuEdit.add(new JMenuItem("붙여넣기"));
		menuEdit.addSeparator();// 구분선 넣기
		selectAll.setAccelerator(KeyStroke.getKeyStroke('A', InputEvent.CTRL_DOWN_MASK));
		menuEdit.add(selectAll);
		selectAll.addActionListener(eventSelectAll());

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
				JDialog login = new JDialog();
				//JTextField id = new JTextField();
				JPasswordField pw = new JPasswordField(10);
				JButton loginBtn = new JButton("LOGON");
				login.setTitle("Logon");
				login.setLayout(new FlowLayout());
				login.add(pw);
				login.add(loginBtn);
				login.setSize(300, 300);
				login.setVisible(true);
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
				// 다른 사람이 개발한 폰트 선택 창입니다. https://bhiggs.x10hosting.com/Courses/JavaProgramming/Swing/Dialogs/FontChooserDialog.htm
				Font font = FontChooser.showDialog(jTextArea, "서체를 선택하세요");
				if (font != null) {// 서체 변경을 하지 않은 경우 방지용
					jTextArea.setFont(font);// 조금 더 좋은 방법이 없을까?
					defaultFont = font;
					bottomField.setText("서체가 " + defaultFont.getFontName() + "으로 변경되었습니다.");
					bottomFontInfo.setText(defaultFont.getFontName() + " / " + defaultFont.getSize());
				}
			}
		};
		return ac;
	}

	private String readFile(File file) {
		StringBuilder sb = new StringBuilder();
		try {
			BufferedReader br = new BufferedReader(new FileReader(file));
			String read = "";
			bottomField.setText("파일을 읽고 있습니다.");
			while ((read = br.readLine()) != null) {
				sb.append(read + System.lineSeparator());
				countLine++;
			}
			br.close();
			bottomField.setText(file.getName() + " 파일을 불러왔습니다.");
			this.setTitle(file.getName());
			path = file.getPath(); // 경로 저장하기
		} catch (FileNotFoundException e) {
			bottomField.setText("파일이 없습니다. 다시 확인해주세요.");
		} catch (IOException e) {
			bottomField.setText("파일을 읽을 수 없습니다");
		}
		return sb.toString();
	}

	private void saveFile(File file) {
		try {
			PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(file)));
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
				path = ""; // 경로 초기화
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
	}

	private ActionListener eventExit() {
		ActionListener ac = new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				dispose();// 프레임 닫기 : 여러 프레임이 떠 있을 경우 하나의 프레임만 닫기
			}
		};
		return ac;
	}

	private ActionListener eventHelp() {
		ActionListener ac = new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				JOptionPane.showMessageDialog(jTextArea,
						"Notepad 프로그램 1.0.0\n제작날짜 : 2024년 7월 10일\n" 
							+ "제작자 : poseidon\nemail : poseidon@kakao.com\n"
							+ "blog : blog.naver.com/wisejia\n기 타 : 서체 선택 기능은 다른 사람의 작품임",
						"정보", JOptionPane.INFORMATION_MESSAGE, new ImageIcon("c:\\temp\\trident.png"));
			}
		};
		return ac;
	}

	private ActionListener eventSelectAll() {
		ActionListener ac = new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				jTextArea.selectAll();
				bottomField.setText("전체 선택");
			};
		};
		return ac;
	}

	private ActionListener eventSave() {
		ActionListener ac = new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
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
					saveFile(new File(path));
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