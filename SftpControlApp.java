import javax.swing.*; 
import java.awt.event.*;
import java.io.*;

public class SftpControlApp extends JFrame {
    private JLabel statusLabel;

    public SftpControlApp() {
        setTitle("Control SFTP");
        setSize(300, 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JButton startButton = new JButton("Iniciar");
        startButton.setBounds(30, 30, 100, 30);
        add(startButton);

        JButton stopButton = new JButton("Apagar");
        stopButton.setBounds(150, 30, 100, 30);
        add(stopButton);

        statusLabel = new JLabel("Estado: Desconocido");
        statusLabel.setBounds(30, 80, 220, 30);
        add(statusLabel);

        // Acción para iniciar el servicio
        startButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                ejecutarComando("net start sshd");
                statusLabel.setText("Estado: Iniciado");
            }
        });

        // Acción para detener el servicio
        stopButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                ejecutarComando("net stop sshd");
                statusLabel.setText("Estado: Apagado");
            }
        });
    }

    private void ejecutarComando(String comando) {
        try {
            Process p = Runtime.getRuntime().exec(comando);
            p.waitFor();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al ejecutar: " + comando);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new SftpControlApp().setVisible(true);
        });
    }
}
