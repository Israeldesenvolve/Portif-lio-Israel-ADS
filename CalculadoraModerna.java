import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class CalculadoraModerna extends JFrame {
    private JTextField display;
    private String operadorAtual = "";
    private double primeiroNumero = 0;
    private boolean iniciarNovoNumero = true;
    
    // Cores modernas
    private final Color COR_FUNDO = new Color(30, 30, 30);
    private final Color COR_DISPLAY = new Color(45, 45, 45);
    private final Color COR_NUMERO = new Color(70, 70, 70);
    private final Color COR_OPERADOR = new Color(255, 149, 0);
    private final Color COR_ESPECIAL = new Color(60, 60, 60);
    private final Color COR_TEXTO = Color.WHITE;
    private final Color COR_IGUAL = new Color(76, 175, 80);
    
    public CalculadoraModerna() {
        configurarJanela();
        criarInterface();
        setVisible(true);
    }
    
    private void configurarJanela() {
        setTitle("Calculadora Moderna");
        setSize(400, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        getContentPane().setBackground(COR_FUNDO);
    }
    
    private void criarInterface() {
        setLayout(new BorderLayout(10, 10));
        
        // Painel do display
        JPanel painelDisplay = criarPainelDisplay();
        add(painelDisplay, BorderLayout.NORTH);
        
        // Painel dos botões
        JPanel painelBotoes = criarPainelBotoes();
        add(painelBotoes, BorderLayout.CENTER);
        
        // Margem ao redor
        ((JPanel)getContentPane()).setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
    }
    
    private JPanel criarPainelDisplay() {
        JPanel painel = new JPanel(new BorderLayout());
        painel.setBackground(COR_FUNDO);
        painel.setPreferredSize(new Dimension(360, 120));
        
        display = new JTextField("0");
        display.setFont(new Font("Segoe UI", Font.BOLD, 48));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setEditable(false);
        display.setBackground(COR_DISPLAY);
        display.setForeground(COR_TEXTO);
        display.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(COR_DISPLAY, 2, true),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));
        
        painel.add(display, BorderLayout.CENTER);
        return painel;
    }
    
    private JPanel criarPainelBotoes() {
        JPanel painel = new JPanel(new GridLayout(5, 4, 10, 10));
        painel.setBackground(COR_FUNDO);
        
        String[][] botoes = {
            {"C", "⌫", "%", "÷"},
            {"7", "8", "9", "×"},
            {"4", "5", "6", "−"},
            {"1", "2", "3", "+"},
            {"±", "0", ".", "="}
        };
        
        for (String[] linha : botoes) {
            for (String texto : linha) {
                JButton botao = criarBotao(texto);
                painel.add(botao);
            }
        }
        
        return painel;
    }
    
    private JButton criarBotao(String texto) {
        JButton botao = new JButton(texto) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Cor de fundo do botão
                if (getModel().isPressed()) {
                    g2.setColor(getBackground().darker());
                } else if (getModel().isRollover()) {
                    g2.setColor(getBackground().brighter());
                } else {
                    g2.setColor(getBackground());
                }
                
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                g2.dispose();
                
                super.paintComponent(g);
            }
        };
        
        botao.setFont(new Font("Segoe UI", Font.BOLD, 24));
        botao.setForeground(COR_TEXTO);
        botao.setFocusPainted(false);
        botao.setBorderPainted(false);
        botao.setContentAreaFilled(false);
        botao.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // Define cores específicas
        if (texto.matches("[0-9]")) {
            botao.setBackground(COR_NUMERO);
        } else if (texto.matches("[÷×−+]")) {
            botao.setBackground(COR_OPERADOR);
        } else if (texto.equals("=")) {
            botao.setBackground(COR_IGUAL);
        } else {
            botao.setBackground(COR_ESPECIAL);
        }
        
        // Adiciona ação ao botão
        botao.addActionListener(e -> processarBotao(texto));
        
        // Efeito hover
        botao.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                botao.repaint();
            }
            public void mouseExited(MouseEvent e) {
                botao.repaint();
            }
        });
        
        return botao;
    }
    
    private void processarBotao(String texto) {
        try {
            switch (texto) {
                case "C":
                    limpar();
                    break;
                case "⌫":
                    apagar();
                    break;
                case "±":
                    inverterSinal();
                    break;
                case "=":
                    calcularResultado();
                    break;
                case "+":
                case "−":
                case "×":
                case "÷":
                case "%":
                    definirOperador(texto);
                    break;
                case ".":
                    adicionarPonto();
                    break;
                default:
                    adicionarNumero(texto);
                    break;
            }
        } catch (Exception ex) {
            display.setText("Erro");
            iniciarNovoNumero = true;
        }
    }
    
    private void limpar() {
        display.setText("0");
        primeiroNumero = 0;
        operadorAtual = "";
        iniciarNovoNumero = true;
    }
    
    private void apagar() {
        String texto = display.getText();
        if (texto.length() > 1) {
            display.setText(texto.substring(0, texto.length() - 1));
        } else {
            display.setText("0");
            iniciarNovoNumero = true;
        }
    }
    
    private void inverterSinal() {
        double valor = Double.parseDouble(display.getText());
        valor *= -1;
        display.setText(formatarNumero(valor));
    }
    
    private void adicionarNumero(String numero) {
        if (iniciarNovoNumero) {
            display.setText(numero);
            iniciarNovoNumero = false;
        } else {
            if (display.getText().equals("0")) {
                display.setText(numero);
            } else {
                display.setText(display.getText() + numero);
            }
        }
    }
    
    private void adicionarPonto() {
        if (iniciarNovoNumero) {
            display.setText("0.");
            iniciarNovoNumero = false;
        } else if (!display.getText().contains(".")) {
            display.setText(display.getText() + ".");
        }
    }
    
    private void definirOperador(String operador) {
        if (!operadorAtual.isEmpty() && !iniciarNovoNumero) {
            calcularResultado();
        }
        primeiroNumero = Double.parseDouble(display.getText());
        operadorAtual = operador;
        iniciarNovoNumero = true;
    }
    
    private void calcularResultado() {
        if (operadorAtual.isEmpty()) return;
        
        double segundoNumero = Double.parseDouble(display.getText());
        double resultado = 0;
        
        switch (operadorAtual) {
            case "+":
                resultado = primeiroNumero + segundoNumero;
                break;
            case "−":
                resultado = primeiroNumero - segundoNumero;
                break;
            case "×":
                resultado = primeiroNumero * segundoNumero;
                break;
            case "÷":
                if (segundoNumero != 0) {
                    resultado = primeiroNumero / segundoNumero;
                } else {
                    display.setText("Erro: Div/0");
                    iniciarNovoNumero = true;
                    operadorAtual = "";
                    return;
                }
                break;
            case "%":
                resultado = primeiroNumero % segundoNumero;
                break;
        }
        
        display.setText(formatarNumero(resultado));
        operadorAtual = "";
        iniciarNovoNumero = true;
    }
    
    private String formatarNumero(double numero) {
        if (numero == (long) numero) {
            return String.format("%d", (long) numero);
        } else {
            String resultado = String.format("%.8f", numero);
            resultado = resultado.replaceAll("0+$", "").replaceAll("\\.$", "");
            return resultado;
        }
    }
    
    public static void main(String[] args) {
        // Configura o look and feel para ficar mais moderno
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // Cria a calculadora na thread do Swing
        SwingUtilities.invokeLater(() -> new CalculadoraModerna());
    }
}
