package ui;

import fachada.ReproductorFachada;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.plaf.basic.BasicScrollBarUI;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class VentanaPrincipal extends JFrame {

    private static final Color BG_APP      = new Color(18,  18,  18);
    private static final Color BG_SIDEBAR  = new Color(28,  28,  28);
    private static final Color BG_PLAYER   = new Color(24,  24,  24);
    private static final Color BG_ROW_ALT  = new Color(22,  22,  22);
    private static final Color BG_ROW_HOV  = new Color(42,  42,  42);
    private static final Color BG_ROW_SEL  = new Color(50,  50,  50);
    private static final Color ACCENT      = new Color(252,  60,  60);
    private static final Color TEXT_PRI    = new Color(255, 255, 255);
    private static final Color TEXT_SEC    = new Color(160, 160, 160);
    private static final Color TEXT_DIM    = new Color( 85,  85,  85);
    private static final Color SEP        = new Color( 48,  48,  48);
    private static final Color PROG_BG    = new Color( 60,  60,  60);

    private static final Color TAG_FACHADA  = new Color(252,  60,  60);
    private static final Color TAG_AUTH     = new Color( 96, 165, 250);
    private static final Color TAG_BUSCADOR = new Color(167, 139, 250);
    private static final Color TAG_LIC      = new Color( 52, 211, 153);
    private static final Color TAG_DESC     = new Color(251, 146,  60);
    private static final Color TAG_VOL      = new Color(244, 114, 182);
    private static final Color TAG_PLAYER   = new Color(252,  60,  60);

    private static final Font F_LARGE = new Font("SansSerif", Font.BOLD,  22);
    private static final Font F_TITLE = new Font("SansSerif", Font.BOLD,  14);
    private static final Font F_BODY  = new Font("SansSerif", Font.PLAIN, 13);
    private static final Font F_SMALL = new Font("SansSerif", Font.PLAIN, 11);
    private static final Font F_MONO  = new Font("Monospaced", Font.PLAIN, 11);

    private final ReproductorFachada fachada;
    private Cancion cancionActual = null;
    private boolean reproduciendo = false;
    private Timer   progressTimer;
    private int     progressVal   = 0;

    private JLabel  lblTitulo, lblArtista, lblEmoji;
    private JButton btnPlay, btnPrev, btnNext;
    private JSlider sliderVol;
    private JLabel  lblVol, lblTimeL, lblTimeR;
    private JPanel  progressFill;
    private JList<Cancion> lista;
    private JPanel  panelLog;
    private JScrollPane scrollLog;

    private static final List<Cancion> CATALOGO = List.of(
        new Cancion("Breaking my heart", "Mint Control",   "5:55", "♛"),
        new Cancion("Blinding Lights",   "The Weeknd",    "3:20", "✦"),
        new Cancion("The vatican",           "Melanie Martinez", "3:14", "◆"),
        new Cancion("Shape of You",      "Ed Sheeran",    "3:53", "♬"),
        new Cancion("Marionette",           "ABA",   "3:21", "✿"),
        new Cancion("Fresh out the slammer",         "Taylor Swift",  "3:20", "★"),
        new Cancion("As It Was",         "Harry Styles",  "2:37", "◉"),
        new Cancion("She loves control",        "Camila Cabello",      "3:23", "♦")
    );

    public VentanaPrincipal() {
        fachada = new ReproductorFachada("Laura");
        fachada.setLogCallback(this::agregarLog);
        setTitle("Music");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1020, 660);
        setMinimumSize(new Dimension(860, 560));
        setLocationRelativeTo(null);
        getContentPane().setBackground(BG_APP);
        setLayout(new BorderLayout());
        add(crearSidebar(),  BorderLayout.WEST);
        add(crearCentro(),   BorderLayout.CENTER);
        add(crearPlayer(),   BorderLayout.SOUTH);
    }


    private JPanel crearSidebar() {
        JPanel sb = new JPanel();
        sb.setLayout(new BoxLayout(sb, BoxLayout.Y_AXIS));
        sb.setBackground(BG_SIDEBAR);
        sb.setPreferredSize(new Dimension(200, 0));
        sb.setBorder(new MatteBorder(0, 0, 0, 1, SEP));

        sb.add(Box.createVerticalStrut(20));
        sb.add(sideSection("BIBLIOTECA"));
        sb.add(sideRow("♪  Inicio",       false));
        sb.add(sideRow("♫  Recientes",    false));
        sb.add(sideRow("★  Favoritas",    false));
        sb.add(sideRow("♬  Canciones",    true));
        sb.add(Box.createVerticalStrut(18));
        sb.add(sideSection("SUBSISTEMAS"));
        sb.add(sideRow("●  Auth",         false));
        sb.add(sideRow("●  Buscador",     false));
        sb.add(sideRow("●  Licencias",    false));
        sb.add(sideRow("●  Descarga",     false));
        sb.add(sideRow("●  Reproductor",  false));
        sb.add(Box.createVerticalGlue());

        JPanel usr = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 10));
        usr.setOpaque(false);
        usr.setBorder(new MatteBorder(1, 0, 0, 0, SEP));

        JLabel av = new JLabel("L", SwingConstants.CENTER) {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(ACCENT);
                g2.fillOval(0, 0, getWidth(), getHeight());
                g2.setColor(Color.WHITE);
                g2.setFont(new Font("SansSerif", Font.BOLD, 12));
                FontMetrics fm = g2.getFontMetrics();
                g2.drawString("L", (getWidth() - fm.stringWidth("L")) / 2,
                    (getHeight() + fm.getAscent() - fm.getDescent()) / 2);
                g2.dispose();
            }
        };
        av.setPreferredSize(new Dimension(28, 28));
        av.setOpaque(false);

        JLabel uname = new JLabel("Rebeca · Premium");
        uname.setFont(F_SMALL);
        uname.setForeground(TEXT_SEC);

        usr.add(av); usr.add(uname);
        sb.add(usr);
        return sb;
    }

    private JLabel sideSection(String txt) {
        JLabel l = new JLabel(txt);
        l.setFont(new Font("SansSerif", Font.BOLD, 10));
        l.setForeground(TEXT_DIM);
        l.setBorder(new EmptyBorder(4, 16, 4, 0));
        l.setAlignmentX(LEFT_ALIGNMENT);
        return l;
    }

    private JPanel sideRow(String txt, boolean sel) {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT, 14, 7));
        p.setBackground(sel ? BG_ROW_SEL : BG_SIDEBAR);
        p.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        p.setAlignmentX(LEFT_ALIGNMENT);
        JLabel l = new JLabel(txt);
        l.setFont(sel ? F_TITLE : F_BODY);
        l.setForeground(sel ? TEXT_PRI : TEXT_SEC);
        if (sel) {
            JPanel accent = new JPanel();
            accent.setBackground(ACCENT);
            accent.setPreferredSize(new Dimension(3, 20));
            p.add(accent);
        }
        p.add(l);
        p.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { if (!sel) p.setBackground(BG_ROW_HOV); }
            public void mouseExited(MouseEvent e)  { if (!sel) p.setBackground(BG_SIDEBAR); }
        });
        return p;
    }

    private JPanel crearCentro() {
        JPanel p = new JPanel(new GridLayout(1, 2, 1, 0));
        p.setBackground(SEP);
        p.add(crearTablaCanciones());
        p.add(crearPanelLog());
        return p;
    }

    private JPanel crearTablaCanciones() {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(BG_APP);

        JPanel hdr = new JPanel(new BorderLayout());
        hdr.setBackground(BG_APP);
        hdr.setBorder(new CompoundBorder(
            new MatteBorder(0, 0, 1, 0, SEP),
            new EmptyBorder(18, 22, 12, 22)
        ));
        JLabel title = new JLabel("Canciones");
        title.setFont(F_LARGE);
        title.setForeground(TEXT_PRI);
        JLabel hint = new JLabel("Doble clic para reproducir");
        hint.setFont(F_SMALL);
        hint.setForeground(TEXT_DIM);
        hdr.add(title, BorderLayout.WEST);
        hdr.add(hint,  BorderLayout.EAST);

        JPanel cols = new JPanel(new GridLayout(1, 3));
        cols.setBackground(new Color(20, 20, 20));
        cols.setBorder(new CompoundBorder(
            new MatteBorder(0, 0, 1, 0, SEP),
            new EmptyBorder(5, 22, 5, 22)
        ));
        for (String c : new String[]{"TÍTULO", "ARTISTA", "DURACIÓN"}) {
            JLabel cl = new JLabel(c);
            cl.setFont(new Font("SansSerif", Font.BOLD, 10));
            cl.setForeground(TEXT_DIM);
            cols.add(cl);
        }

        DefaultListModel<Cancion> model = new DefaultListModel<>();
        CATALOGO.forEach(model::addElement);
        lista = new JList<>(model);
        lista.setCellRenderer(new SongRenderer());
        lista.setBackground(BG_APP);
        lista.setBorder(null);
        lista.setFixedCellHeight(52);
        lista.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    Cancion c = lista.getSelectedValue();
                    if (c != null) accionReproducir(c);
                }
            }
        });

        JScrollPane scroll = new JScrollPane(lista);
        scroll.setBorder(null);
        scroll.getViewport().setBackground(BG_APP);
        scroll.getVerticalScrollBar().setUI(new ThinBar());

        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(BG_APP);
        top.add(hdr,  BorderLayout.NORTH);
        top.add(cols, BorderLayout.SOUTH);

        p.add(top,    BorderLayout.NORTH);
        p.add(scroll, BorderLayout.CENTER);
        return p;
    }

    private JPanel crearPanelLog() {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(BG_SIDEBAR);

        JPanel hdr = new JPanel(new BorderLayout());
        hdr.setBackground(BG_SIDEBAR);
        hdr.setBorder(new CompoundBorder(
            new MatteBorder(0, 0, 1, 0, SEP),
            new EmptyBorder(18, 18, 12, 18)
        ));
        JLabel tit = new JLabel("Proceso interno");
        tit.setFont(F_LARGE);
        tit.setForeground(TEXT_PRI);
        JLabel sub = new JLabel("Fachada en acción");
        sub.setFont(F_SMALL);
        sub.setForeground(TEXT_DIM);
        hdr.add(tit, BorderLayout.WEST);
        hdr.add(sub, BorderLayout.EAST);

        panelLog = new JPanel();
        panelLog.setLayout(new BoxLayout(panelLog, BoxLayout.Y_AXIS));
        panelLog.setBackground(BG_SIDEBAR);
        panelLog.setBorder(new EmptyBorder(8, 14, 8, 14));

        scrollLog = new JScrollPane(panelLog);
        scrollLog.setBorder(null);
        scrollLog.getViewport().setBackground(BG_SIDEBAR);
        scrollLog.getVerticalScrollBar().setUI(new ThinBar());

        JPanel leyenda = crearLeyenda();
        p.add(hdr,       BorderLayout.NORTH);
        p.add(scrollLog, BorderLayout.CENTER);
        p.add(leyenda,   BorderLayout.SOUTH);
        return p;
    }

    private JPanel crearLeyenda() {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 7));
        p.setBackground(new Color(20, 20, 20));
        p.setBorder(new MatteBorder(1, 0, 0, 0, SEP));
        Object[][] items = {
            {"Fachada",    TAG_FACHADA}, {"Auth",    TAG_AUTH},
            {"Buscador",   TAG_BUSCADOR},{"Licencias",TAG_LIC},
            {"Descarga",   TAG_DESC},    {"Volumen", TAG_VOL},
            {"Reproductor",TAG_PLAYER}
        };
        for (Object[] it : items) {
            Color c = (Color) it[1];
            JPanel chip = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 0));
            chip.setOpaque(false);
            JPanel dot = new JPanel() {
                protected void paintComponent(Graphics g) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    g2.setColor(c);
                    g2.fillOval(0, 2, 7, 7);
                    g2.dispose();
                }
            };
            dot.setPreferredSize(new Dimension(7, 11));
            dot.setOpaque(false);
            JLabel lbl = new JLabel((String) it[0]);
            lbl.setFont(F_SMALL);
            lbl.setForeground(TEXT_DIM);
            chip.add(dot); chip.add(lbl);
            p.add(chip);
        }
        return p;
    }

    private JPanel crearPlayer() {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(BG_PLAYER);
        p.setBorder(new CompoundBorder(
            new MatteBorder(1, 0, 0, 0, SEP),
            new EmptyBorder(10, 24, 12, 24)
        ));
        p.setPreferredSize(new Dimension(0, 108));

        JPanel left = new JPanel(new FlowLayout(FlowLayout.LEFT, 14, 0));
        left.setOpaque(false);
        left.setPreferredSize(new Dimension(280, 88));

        lblEmoji = new JLabel("♪", SwingConstants.CENTER) {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(42, 42, 42));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        lblEmoji.setFont(new Font("SansSerif", Font.PLAIN, 26));
        lblEmoji.setForeground(TEXT_SEC);
        lblEmoji.setPreferredSize(new Dimension(54, 54));
        lblEmoji.setOpaque(false);

        JPanel info = new JPanel();
        info.setLayout(new BoxLayout(info, BoxLayout.Y_AXIS));
        info.setOpaque(false);
        info.setBorder(new EmptyBorder(10, 0, 0, 0));

        lblTitulo  = new JLabel("Sin reproducción");
        lblTitulo.setFont(F_TITLE);
        lblTitulo.setForeground(TEXT_PRI);

        lblArtista = new JLabel("—");
        lblArtista.setFont(F_SMALL);
        lblArtista.setForeground(TEXT_SEC);

        info.add(lblTitulo);
        info.add(Box.createVerticalStrut(3));
        info.add(lblArtista);

        left.add(lblEmoji); left.add(info);

        JPanel center = new JPanel();
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
        center.setOpaque(false);

        JPanel btns = new JPanel(new FlowLayout(FlowLayout.CENTER, 16, 0));
        btns.setOpaque(false);

        btnPrev = mkCtrlBtn("⏮");
        btnPlay = mkPlayBtn();
        btnNext = mkCtrlBtn("⏭");

        btnPrev.addActionListener(e -> accionAnterior());
        btnPlay.addActionListener(e -> accionPlay());
        btnNext.addActionListener(e -> accionSiguiente());

        btns.add(btnPrev); btns.add(btnPlay); btns.add(btnNext);

        JPanel progRow = new JPanel(new BorderLayout(8, 0));
        progRow.setOpaque(false);
        progRow.setMaximumSize(new Dimension(440, 18));
        progRow.setAlignmentX(CENTER_ALIGNMENT);

        lblTimeL = mkTimeLabel("0:00");
        lblTimeR = mkTimeLabel("0:00");

        JPanel progWrap = new JPanel(new BorderLayout()) {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(PROG_BG);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 4, 4);
                g2.dispose();
            }
        };
        progWrap.setOpaque(false);
        progWrap.setPreferredSize(new Dimension(300, 4));

        progressFill = new JPanel() {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(ACCENT);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 3, 3);
                g2.dispose();
            }
        };
        progressFill.setOpaque(false);
        progressFill.setPreferredSize(new Dimension(0, 4));
        progWrap.add(progressFill, BorderLayout.WEST);

        progRow.add(lblTimeL,  BorderLayout.WEST);
        progRow.add(progWrap,  BorderLayout.CENTER);
        progRow.add(lblTimeR,  BorderLayout.EAST);

        center.add(Box.createVerticalStrut(6));
        center.add(btns);
        center.add(Box.createVerticalStrut(7));
        center.add(progRow);

        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 28));
        right.setOpaque(false);
        right.setPreferredSize(new Dimension(200, 88));

        JLabel volIcon = new JLabel("♪");
        volIcon.setFont(new Font("SansSerif", Font.PLAIN, 13));
        volIcon.setForeground(TEXT_DIM);

        sliderVol = new JSlider(0, 100, 70) {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                int w = getWidth(), h = getHeight(), cy = h / 2;
                int filled = (int)((getValue() / 100.0) * (w - 14));
                g2.setColor(PROG_BG);
                g2.fillRoundRect(7, cy - 2, w - 14, 4, 4, 4);
                g2.setColor(TEXT_SEC);
                g2.fillRoundRect(7, cy - 2, filled, 4, 4, 4);
                g2.setColor(TEXT_PRI);
                g2.fillOval(7 + filled - 5, cy - 5, 10, 10);
                g2.dispose();
            }
        };
        sliderVol.setOpaque(false);
        sliderVol.setPreferredSize(new Dimension(100, 22));
        sliderVol.addChangeListener(e -> {
            int v = sliderVol.getValue();
            lblVol.setText(v + "%");
            if (!sliderVol.getValueIsAdjusting()) fachada.ajustarVolumen(v);
            sliderVol.repaint();
        });

        lblVol = new JLabel("70%");
        lblVol.setFont(F_SMALL);
        lblVol.setForeground(TEXT_DIM);
        lblVol.setPreferredSize(new Dimension(34, 16));

        right.add(volIcon); right.add(sliderVol); right.add(lblVol);

        p.add(left,   BorderLayout.WEST);
        p.add(center, BorderLayout.CENTER);
        p.add(right,  BorderLayout.EAST);
        return p;
    }

    private void accionPlay() {
        if (cancionActual != null && !reproduciendo) accionReproducir(cancionActual);
        else if (cancionActual == null && !CATALOGO.isEmpty()) accionReproducir(CATALOGO.get(0));
    }

    private void accionAnterior() {
        if (cancionActual == null) return;
        int idx = CATALOGO.indexOf(cancionActual);
        if (idx > 0) accionReproducir(CATALOGO.get(idx - 1));
    }

    private void accionSiguiente() {
        if (cancionActual == null) { accionReproducir(CATALOGO.get(0)); return; }
        int idx = CATALOGO.indexOf(cancionActual);
        if (idx < CATALOGO.size() - 1) accionReproducir(CATALOGO.get(idx + 1));
    }

    private void accionReproducir(Cancion cancion) {
        if (progressTimer != null) progressTimer.stop();
        progressVal = 0;
        refreshProgress(0, 1);

        panelLog.removeAll();
        panelLog.revalidate();
        panelLog.repaint();

        lblTitulo.setText("Cargando...");
        lblArtista.setText(cancion.artista);
        lblEmoji.setText("◌");
        lblEmoji.setForeground(TEXT_DIM);
        btnPlay.setText("◌");
        lblTimeL.setText("0:00");
        lblTimeR.setText(cancion.duracion);

        new SwingWorker<Boolean, Void>() {
            protected Boolean doInBackground() { return 
                fachada.reproducir(cancion.titulo); } //unica linea que se utiliza para reproducir.
            protected void done() {
                try {
                    if (get()) {
                        cancionActual = cancion;
                        reproduciendo = true;
                        lblTitulo.setText(cancion.titulo);
                        lblArtista.setText(cancion.artista);
                        lblEmoji.setText(cancion.emoji);
                        lblEmoji.setForeground(ACCENT);
                        btnPlay.setText("⏸");
                        lista.setSelectedValue(cancion, true);
                        lista.repaint();
                        String[] parts = cancion.duracion.split(":");
                        int totalSeg = Integer.parseInt(parts[0]) * 60 + Integer.parseInt(parts[1]);
                        progressTimer = new Timer(totalSeg * 10, null);
                        progressTimer.addActionListener(ev -> {
                            progressVal = Math.min(progressVal + 1, 100);
                            int elapsed = (int)(progressVal / 100.0 * totalSeg);
                            refreshProgress(progressVal, totalSeg);
                            lblTimeL.setText(elapsed / 60 + ":" + String.format("%02d", elapsed % 60));
                            if (progressVal >= 100) progressTimer.stop();
                        });
                        progressTimer.start();
                    }
                } catch (Exception ex) { agregarLog(new String[]{"Error", ex.getMessage()}); }
            }
        }.execute();
    }

    private void refreshProgress(int pct, int totalSeg) {
        if (progressFill.getParent() == null) return;
        int total = progressFill.getParent().getWidth();
        progressFill.setPreferredSize(new Dimension((int)(total * pct / 100.0), 4));
        progressFill.getParent().revalidate();
        progressFill.getParent().repaint();
    }

    private void agregarLog(String[] datos) {
        SwingUtilities.invokeLater(() -> {
            String origen  = datos[0];
            String mensaje = datos[1];
            Color  tagC    = colorDeTag(origen);

            JPanel fila = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 2));
            fila.setOpaque(false);
            fila.setMaximumSize(new Dimension(Integer.MAX_VALUE, 26));

            JPanel dot = new JPanel() {
                protected void paintComponent(Graphics g) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    g2.setColor(tagC);
                    g2.fillOval(0, 3, 7, 7);
                    g2.dispose();
                }
            };
            dot.setPreferredSize(new Dimension(7, 13));
            dot.setOpaque(false);

            JLabel tag = new JLabel(origen);
            tag.setFont(new Font("Monospaced", Font.BOLD, 10));
            tag.setForeground(tagC);
            tag.setPreferredSize(new Dimension(74, 14));

            JLabel msg = new JLabel(mensaje);
            msg.setFont(F_MONO);
            msg.setForeground(TEXT_SEC);

            fila.add(dot); fila.add(tag); fila.add(msg);
            panelLog.add(fila);
            panelLog.add(Box.createVerticalStrut(1));
            panelLog.revalidate();
            panelLog.repaint();

            SwingUtilities.invokeLater(() -> {
                JScrollBar bar = scrollLog.getVerticalScrollBar();
                bar.setValue(bar.getMaximum());
            });
        });
    }

    private Color colorDeTag(String o) {
        return switch (o) {
            case "Fachada"     -> TAG_FACHADA;
            case "Auth"        -> TAG_AUTH;
            case "Buscador"    -> TAG_BUSCADOR;
            case "Licencias"   -> TAG_LIC;
            case "Descarga"    -> TAG_DESC;
            case "Volumen"     -> TAG_VOL;
            case "Reproductor" -> TAG_PLAYER;
            default            -> TEXT_DIM;
        };
    }

    private JButton mkPlayBtn() {
        JButton btn = new JButton("▶") {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fillOval(0, 0, getWidth(), getHeight());
                g2.setColor(getForeground());
                g2.setFont(getFont());
                FontMetrics fm = g2.getFontMetrics();
                String t = getText();
                g2.drawString(t,
                    (getWidth()  - fm.stringWidth(t)) / 2,
                    (getHeight() + fm.getAscent() - fm.getDescent()) / 2);
                g2.dispose();
            }
        };
        btn.setFont(new Font("SansSerif", Font.PLAIN, 18));
        btn.setBackground(TEXT_PRI);
        btn.setForeground(BG_APP);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setContentAreaFilled(false);
        btn.setOpaque(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(40, 40));
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { btn.setBackground(new Color(210,210,210)); }
            public void mouseExited(MouseEvent e)  { btn.setBackground(TEXT_PRI); }
        });
        return btn;
    }

    private JButton mkCtrlBtn(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("SansSerif", Font.PLAIN, 16));
        btn.setForeground(TEXT_SEC);
        btn.setBackground(null);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setContentAreaFilled(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(new EmptyBorder(4, 6, 4, 6));
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { btn.setForeground(TEXT_PRI); }
            public void mouseExited(MouseEvent e)  { btn.setForeground(TEXT_SEC); }
        });
        return btn;
    }

    private JLabel mkTimeLabel(String txt) {
        JLabel l = new JLabel(txt);
        l.setFont(F_MONO);
        l.setForeground(TEXT_DIM);
        l.setPreferredSize(new Dimension(34, 14));
        return l;
    }

    private class SongRenderer extends DefaultListCellRenderer {
        public Component getListCellRendererComponent(
                JList<?> list, Object value, int index,
                boolean isSelected, boolean cellHasFocus) {

            Cancion c = (Cancion) value;
            boolean playing = cancionActual != null
                && cancionActual.titulo.equals(c.titulo) && reproduciendo;

            JPanel row = new JPanel(new GridLayout(1, 3));
            row.setBackground(isSelected ? BG_ROW_SEL
                : (index % 2 == 0 ? BG_APP : BG_ROW_ALT));
            row.setBorder(new CompoundBorder(
                new MatteBorder(0, 0, 1, 0, new Color(32, 32, 32)),
                new EmptyBorder(0, 22, 0, 22)
            ));

            JPanel col1 = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
            col1.setOpaque(false);

            JLabel num = new JLabel(playing ? "▶" : String.valueOf(index + 1), SwingConstants.CENTER);
            num.setFont(playing ? new Font("SansSerif", Font.PLAIN, 13) : F_SMALL);
            num.setForeground(playing ? ACCENT : TEXT_DIM);
            num.setPreferredSize(new Dimension(18, 52));

            JLabel tit = new JLabel(c.titulo);
            tit.setFont(playing ? F_TITLE : F_BODY);
            tit.setForeground(playing ? ACCENT : TEXT_PRI);

            col1.add(num); col1.add(tit);

            JLabel art = new JLabel(c.artista);
            art.setFont(F_BODY);
            art.setForeground(TEXT_SEC);

            JLabel dur = new JLabel(c.duracion, SwingConstants.RIGHT);
            dur.setFont(F_MONO);
            dur.setForeground(TEXT_DIM);

            row.add(col1); row.add(art); row.add(dur);
            return row;
        }
    }


    private static class ThinBar extends BasicScrollBarUI {
        protected void configureScrollBarColors() {
            thumbColor = new Color(75, 75, 75);
            trackColor = new Color(0, 0, 0, 0);
        }
        protected JButton createDecreaseButton(int o) { return ghost(); }
        protected JButton createIncreaseButton(int o) { return ghost(); }
        private JButton ghost() {
            JButton b = new JButton();
            b.setPreferredSize(new Dimension(0, 0));
            return b;
        }
        protected void paintThumb(Graphics g, JComponent c, Rectangle r) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(thumbColor);
            g2.fillRoundRect(r.x + 2, r.y + 2, r.width - 4, r.height - 4, 6, 6);
            g2.dispose();
        }
        protected void paintTrack(Graphics g, JComponent c, Rectangle r) {}
    }
}
