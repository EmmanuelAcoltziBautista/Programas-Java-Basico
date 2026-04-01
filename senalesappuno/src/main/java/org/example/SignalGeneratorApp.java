//Paquete original
package org.example;
//librerias importadas de JAVAFX
import javafx.animation.PauseTransition;
import javafx.animation.SequentialTransition;
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.chart.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.util.Duration;
import javax.sound.sampled.*;
import java.io.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase principal de la aplicación Generador de Señales.
 * Permite a los usuarios generar, visualizar y analizar diferentes tipos de señales (WAV, CSV),
 * así como explorar funciones especiales como biorritmos, series de Fourier,
 * un simulador de procesamiento humano y análisis LTI.
 */
public class SignalGeneratorApp extends Application {

    // Modelos y componentes de la UI [cite: 199, 200]
    private ObservableList<String> signalListModel = FXCollections.observableArrayList(); // Modelo para la lista de señales generadas [cite: 199]
    private ListView<String> signalList = new ListView<>(signalListModel); // Vista de lista para mostrar las señales generadas [cite: 200]
    private String currentSignalFile = null; // Ruta del archivo de la última señal generada [cite: 200]
    private Stage primaryStage; // La ventana principal de la aplicación [cite: 200]
    private String loggedInUsername = null; // Nombre de usuario que ha iniciado sesión [cite: 200]

    // Paleta de colores para la UI [cite: 201]
    private final Color PRIMARY_COLOR = Color.web("#2C3E50"); // Color principal de la interfaz [cite: 201]
    private final Color SECONDARY_COLOR = Color.web("#3498DB"); // Color secundario para botones y acentos [cite: 202]
    private final Color BACKGROUND_COLOR = Color.web("#ECF0F1"); // Color de fondo de la aplicación [cite: 202]
    private final Color CARD_COLOR = Color.web("#FFFFFF"); // Color para paneles y tarjetas [cite: 202]
    private final Color TEXT_COLOR = Color.web("#2C3E50"); // Color para el texto principal [cite: 203]

    private static final int N_DFT = 512; // Número de puntos para la DFT en el analizador LTI [cite: 203]

    /**
     * Punto de entrada principal para la aplicación JavaFX. [cite: 204]
     *
     * @param args Argumentos de la línea de comandos. [cite: 204]
     */
    public static void main(String[] args) {
        launch(args); // Lanza la aplicación JavaFX. [cite: 204]
    }

    /**
     * Método de inicio de la aplicación JavaFX. [cite: 205]
     * Se llama después de que el sistema está listo para que la aplicación comience. [cite: 205]
     *
     * @param primaryStage El escenario principal para esta aplicación. [cite: 205]
     */
    @Override
    public void start(Stage primaryStage) {
        this.primaryStage = primaryStage; // Almacena la referencia al escenario principal. [cite: 205]
        primaryStage.setTitle("Generador de Señales y Análisis LTI"); // Establece el título inicial de la ventana. [cite: 206]
        showLoginScreen(); // Muestra la pantalla de inicio de sesión al iniciar la aplicación. [cite: 206]
    }

    /**
     * Muestra la pantalla de inicio de sesión para la autenticación del usuario. [cite: 206]
     * Incluye campos para usuario y contraseña, un botón de ingreso y un mensaje de error.
     */
    private void showLoginScreen() {
        primaryStage.setTitle("Acceso al Sistema"); // Establece el título de la ventana para la pantalla de login. [cite: 206]

        BorderPane root = new BorderPane(); // Contenedor principal de la pantalla de login. [cite: 207]
        root.setStyle("-fx-background-color: " + toHex(BACKGROUND_COLOR) + ";"); // Establece el color de fondo. [cite: 207]

        VBox card = new VBox(20); // Contenedor para los elementos del formulario de login. [cite: 207]
        card.setAlignment(Pos.CENTER); // Centra los elementos vertical y horizontalmente. [cite: 207]
        card.setPadding(new Insets(40)); // Agrega padding alrededor de la tarjeta. [cite: 207]
        card.setStyle( // Estilos para la tarjeta de login [cite: 208]
                "-fx-background-color: " + toHex(CARD_COLOR) + ";" + // Color de fondo de la tarjeta [cite: 208]
                        "-fx-background-radius: 20;" + // Bordes redondeados [cite: 208]
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.25), 20, 0, 0, 5);" // Sombra para un efecto de elevación [cite: 208]
        );

        Label titleLabel = new Label("Inicio de Sesión"); // Título de la pantalla de login. [cite: 209]
        titleLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 26)); // Fuente y tamaño del título. [cite: 209]
        titleLabel.setTextFill(PRIMARY_COLOR); // Color del texto del título. [cite: 209]

        TextField usernameField = new TextField(); // Campo de texto para el nombre de usuario. [cite: 209]
        usernameField.setPromptText("Usuario"); // Texto de sugerencia. [cite: 209]
        usernameField.setMaxWidth(260); // Ancho máximo del campo. [cite: 209]
        usernameField.setStyle("-fx-font-size: 14px; -fx-background-radius: 10;"); // Estilo del campo de usuario. [cite: 210]

        PasswordField passwordField = new PasswordField(); // Campo de texto para la contraseña. [cite: 210]
        passwordField.setPromptText("Contraseña"); // Texto de sugerencia. [cite: 210]
        passwordField.setMaxWidth(260); // Ancho máximo del campo. [cite: 210]
        passwordField.setStyle("-fx-font-size: 14px; -fx-background-radius: 10;"); // Estilo del campo de contraseña. [cite: 210]

        Button loginButton = createStyledButton("Ingresar"); // Botón de inicio de sesión. [cite: 210]
        loginButton.setMaxWidth(260); // Ancho máximo del botón. [cite: 210]

        Label messageLabel = new Label(); // Etiqueta para mostrar mensajes de error o éxito. [cite: 211]
        messageLabel.setTextFill(Color.RED); // Color del texto del mensaje (rojo para errores). [cite: 211]
        messageLabel.setFont(Font.font("Segoe UI", 12)); // Fuente y tamaño del mensaje. [cite: 211]
        messageLabel.setWrapText(true); // Permite que el texto se ajuste en varias líneas. [cite: 211]
        messageLabel.setAlignment(Pos.CENTER); // Centra el texto del mensaje. [cite: 211]
        messageLabel.setMaxWidth(260); // Ancho máximo del mensaje. [cite: 211]

        loginButton.setOnAction(e -> { // Acción al hacer clic en el botón de login. [cite: 212]
            String username = usernameField.getText().trim(); // Obtiene el texto del usuario y elimina espacios. [cite: 212]
            String password = passwordField.getText().trim(); // Obtiene el texto de la contraseña y elimina espacios. [cite: 212]

            if (username.isEmpty() || password.isEmpty()) { // Verifica si los campos están vacíos. [cite: 212]
                messageLabel.setText("Por favor ingrese usuario y contraseña."); // Muestra mensaje de error. [cite: 212]
                return;
            }

            if (AuthService.validarUsuario(username, password)) { // Llama al servicio de autenticación. [cite: 213]
                initializeMainApp(username); // Si las credenciales son correctas, inicializa la aplicación principal. [cite: 213]
            } else {
                messageLabel.setText("Credenciales incorrectas. Intente de nuevo."); // Muestra mensaje de credenciales incorrectas. [cite: 213]
            }
        });

        card.getChildren().addAll(titleLabel, usernameField, passwordField, loginButton, messageLabel); // Agrega todos los elementos a la tarjeta. [cite: 214]
        root.setCenter(card); // Centra la tarjeta en el contenedor principal. [cite: 214]

        Scene scene = new Scene(root, 420, 380); // Crea la escena con el contenedor principal y dimensiones. [cite: 214]
        primaryStage.setScene(scene); // Establece la escena en la ventana principal. [cite: 214]
        primaryStage.setResizable(false); // La ventana de login no es redimensionable. [cite: 214]
        primaryStage.centerOnScreen(); // Centra la ventana en la pantalla. [cite: 214]
        primaryStage.show(); // Muestra la ventana. [cite: 214]
    }

    /**
     * Inicializa y muestra la interfaz principal de la aplicación después de un inicio de sesión exitoso.
     *
     * @param username El nombre de usuario que ha iniciado sesión. [cite: 215]
     */
    private void initializeMainApp(String username) {
        this.loggedInUsername = username; // Almacena el nombre de usuario que ha iniciado sesión. [cite: 215]
        primaryStage.setTitle("Generador de Señales"); // Establece el título de la ventana principal. [cite: 216]

        BorderPane root = new BorderPane(); // Contenedor principal de la aplicación. [cite: 216]
        root.setStyle("-fx-background-color: " + toHex(BACKGROUND_COLOR) + ";"); // Establece el color de fondo. [cite: 216]

        Label titleLabel = new Label("Generador de Señales"); // Título principal de la aplicación. [cite: 217]
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 28)); // Fuente y tamaño del título. [cite: 217]
        titleLabel.setTextFill(PRIMARY_COLOR); // Color del texto del título. [cite: 217]

        Label welcomeLabel = new Label("Bienvenido, " + loggedInUsername); // Mensaje de bienvenida con el nombre de usuario. [cite: 217]
        welcomeLabel.setFont(Font.font("Arial", FontWeight.BOLD, 28)); // Fuente y tamaño del mensaje de bienvenida. [cite: 218]
        welcomeLabel.setTextFill(PRIMARY_COLOR); // Color del texto del mensaje de bienvenida. [cite: 218]

        Button logoutButton = createStyledButton("Cerrar Sesión"); // Botón para cerrar sesión. [cite: 218]
        logoutButton.setOnAction(e -> logout()); // Acción al hacer clic en el botón de cerrar sesión. [cite: 218]

        Region spacer = new Region(); // Espaciador para empujar elementos. [cite: 218]
        HBox.setHgrow(spacer, Priority.ALWAYS); // Hace que el espaciador ocupe todo el espacio disponible. [cite: 218]

        HBox headerContent = new HBox(20, titleLabel, spacer, welcomeLabel, logoutButton); // Contenido del encabezado (título, bienvenida, cerrar sesión). [cite: 219]
        headerContent.setAlignment(Pos.CENTER_LEFT); // Alinea el contenido a la izquierda. [cite: 219]
        headerContent.setPadding(new Insets(20)); // Agrega padding al encabezado. [cite: 219]
        headerContent.setStyle("-fx-background-color: " + toHex(CARD_COLOR) + "; " + // Estilo de fondo del encabezado. [cite: 220]
                "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.1), 10, 0, 0, 0);"); // Sombra para el encabezado. [cite: 220]
        root.setTop(headerContent); // Coloca el encabezado en la parte superior del BorderPane. [cite: 221]

        VBox buttonPanel = new VBox(15); // Panel vertical para los botones de generación de señales. [cite: 221]
        buttonPanel.setPadding(new Insets(20)); // Agrega padding al panel de botones. [cite: 221]
        buttonPanel.setStyle("-fx-background-color: " + toHex(CARD_COLOR) + "; " + // Estilo de fondo del panel de botones. [cite: 221]
                "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.1), 10, 0, 0, 0);"); // Sombra para el panel de botones. [cite: 221]

        TitledPane wavSection = createSection("Señales WAV", createWavButtons()); // Sección para botones de señales WAV. [cite: 222]
        TitledPane csvSection = createSection("Señales CSV", createCsvButtons()); // Sección para botones de señales CSV. [cite: 222]
        TitledPane specialSection = createSection("Funciones Especiales", createSpecialButtons()); // Sección para funciones especiales. [cite: 222]
        buttonPanel.getChildren().addAll(wavSection, csvSection, specialSection); // Agrega las secciones al panel de botones. [cite: 223]
        root.setLeft(buttonPanel); // Coloca el panel de botones a la izquierda del BorderPane. [cite: 223]

        VBox listPanel = new VBox(10); // Panel vertical para la lista de señales generadas. [cite: 223]
        listPanel.setPadding(new Insets(20)); // Agrega padding al panel de la lista. [cite: 223]
        listPanel.setStyle("-fx-background-color: " + toHex(CARD_COLOR) + "; " + // Estilo de fondo del panel de la lista. [cite: 224]
                "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.1), 10, 0, 0, 0);"); // Sombra para el panel de la lista. [cite: 224]

        Label listTitle = new Label("Historial de Señales"); // Título para la lista de señales. [cite: 225]
        listTitle.setFont(Font.font("Arial", FontWeight.BOLD, 16)); // Fuente y tamaño del título de la lista. [cite: 225]
        listTitle.setTextFill(PRIMARY_COLOR); // Color del texto del título de la lista. [cite: 225]

        signalList.setPlaceholder(new Label("No hay señales generadas aún")); // Texto de marcador de posición para la lista vacía. [cite: 225]
        signalList.setStyle("-fx-control-inner-background: " + toHex(CARD_COLOR) + "; " + // Estilo de fondo interno de la lista. [cite: 226]
                "-fx-font-size: 14px;"); // Tamaño de fuente para los elementos de la lista. [cite: 226]
        ScrollPane scrollPane = new ScrollPane(signalList); // Envuelve la lista en un ScrollPane para desplazamiento. [cite: 227]
        scrollPane.setFitToWidth(true); // Hace que el ScrollPane se ajuste al ancho de su contenido. [cite: 227]
        scrollPane.setStyle("-fx-background: " + toHex(CARD_COLOR) + ";"); // Estilo de fondo del ScrollPane. [cite: 227]

        listPanel.getChildren().addAll(listTitle, scrollPane); // Agrega el título y el ScrollPane a la lista. [cite: 227]
        root.setCenter(listPanel); // Coloca el panel de la lista en el centro del BorderPane. [cite: 227]

        Scene scene = new Scene(root, 1000, 700); // Crea la escena principal con el contenedor y dimensiones. [cite: 228]
        primaryStage.setScene(scene); // Establece la escena en la ventana principal. [cite: 228]
        primaryStage.setResizable(true); // La ventana principal es redimensionable. [cite: 228]
        primaryStage.centerOnScreen(); // Centra la ventana en la pantalla. [cite: 228]
        primaryStage.show(); // Muestra la ventana principal. [cite: 228]
    }

    /**
     * Cierra la sesión del usuario actual, limpia los datos de la sesión y muestra la pantalla de inicio de sesión.
     */
    private void logout() {
        loggedInUsername = null; // Reinicia el nombre de usuario logeado. [cite: 229]
        signalListModel.clear(); // Limpia la lista de señales generadas. [cite: 229]
        currentSignalFile = null; // Limpia la referencia al archivo de señal actual. [cite: 230]
        showLoginScreen(); // Muestra la pantalla de inicio de sesión nuevamente. [cite: 230]
    }

    /**
     * Crea un TitledPane con un título y un contenido dados.
     * Utilizado para organizar las secciones de botones en la interfaz principal.
     *
     * @param title El título del TitledPane. [cite: 230]
     * @param content El nodo VBox que contiene los botones para la sección. [cite: 230]
     * @return Un TitledPane configurado. [cite: 230]
     */
    private TitledPane createSection(String title, VBox content) {
        TitledPane section = new TitledPane(title, content); // Crea un TitledPane con el título y contenido. [cite: 230]
        section.setStyle("-fx-text-fill: " + toHex(PRIMARY_COLOR) + "; " + // Establece el color del texto del título. [cite: 231]
                "-fx-font-weight: bold;"); // Pone el texto del título en negrita. [cite: 231]
        section.setExpanded(true); // La sección está expandida por defecto. [cite: 232]
        section.setAnimated(false); // Deshabilita la animación de expansión/colapso. [cite: 232]
        return section;
    }

    /**
     * Crea y devuelve un VBox que contiene los botones para generar señales WAV.
     *
     * @return Un VBox con botones de señales WAV. [cite: 232]
     */
    private VBox createWavButtons() {
        VBox box = new VBox(10); // Crea un VBox con espaciado de 10 entre elementos. [cite: 232]
        box.setPadding(new Insets(10)); // Agrega padding alrededor del VBox. [cite: 233]

        Button sineWavButton = createStyledButton("Señal Senoidal (WAV)"); // Botón para señal senoidal. [cite: 233]
        Button analogButton = createStyledButton("Señal Analógica (WAV)"); // Botón para señal analógica compleja. [cite: 233]
        Button digitalButton = createStyledButton("Señal Digital (WAV)"); // Botón para señal digital (cuadrada). [cite: 233]

        sineWavButton.setOnAction(e -> generateSignal("sine")); // Asigna acción para generar señal senoidal. [cite: 234]
        analogButton.setOnAction(e -> generateSignal("analog")); // Asigna acción para generar señal analógica. [cite: 234]
        digitalButton.setOnAction(e -> generateSignal("digital")); // Asigna acción para generar señal digital. [cite: 234]

        box.getChildren().addAll(sineWavButton, analogButton, digitalButton); // Agrega los botones al VBox. [cite: 234]
        return box;
    }

    /**
     * Crea y devuelve un VBox que contiene los botones para generar señales CSV.
     *
     * @return Un VBox con botones de señales CSV. [cite: 235]
     */
    private VBox createCsvButtons() {
        VBox box = new VBox(10); // Crea un VBox con espaciado de 10 entre elementos. [cite: 235]
        box.setPadding(new Insets(10)); // Agrega padding alrededor del VBox. [cite: 236]

        Button sineCsvButton = createStyledButton("Señal Senoidal (CSV)"); // Botón para señal senoidal CSV. [cite: 236]
        Button squareCsvButton = createStyledButton("Señal Cuadrada (CSV)"); // Botón para señal cuadrada CSV. [cite: 236]
        Button triangleCsvButton = createStyledButton("Señal Triangular (CSV)"); // Botón para señal triangular CSV. [cite: 236]
        Button sawtoothCsvButton = createStyledButton("Señal Diente de Sierra (CSV)"); // Botón para señal diente de sierra CSV. [cite: 237]

        sineCsvButton.setOnAction(e -> generateCSVSignal("sine")); // Asigna acción para senoidal CSV. [cite: 237]
        squareCsvButton.setOnAction(e -> generateCSVSignal("square")); // Asigna acción para cuadrada CSV. [cite: 237]
        triangleCsvButton.setOnAction(e -> generateCSVSignal("triangle")); // Asigna acción para triangular CSV. [cite: 237]
        sawtoothCsvButton.setOnAction(e -> generateCSVSignal("sawtooth")); // Asigna acción para diente de sierra CSV. [cite: 237]

        box.getChildren().addAll(sineCsvButton, squareCsvButton, triangleCsvButton, sawtoothCsvButton); // Agrega los botones al VBox. [cite: 238]
        return box;
    }

    /**
     * Crea y devuelve un VBox que contiene los botones para funciones especiales.
     *
     * @return Un VBox con botones de funciones especiales. [cite: 238]
     */
    private VBox createSpecialButtons() {
        VBox box = new VBox(10); // Crea un VBox con espaciado de 10 entre elementos. [cite: 239]
        box.setPadding(new Insets(10)); // Agrega padding alrededor del VBox. [cite: 239]

        Button biorhythmButton = createStyledButton("Generar Biorritmo"); // Botón para generar biorritmo. [cite: 239]
        Button fourierButton = createStyledButton("Serie de Fourier"); // Botón para generar serie de Fourier. [cite: 239]
        Button playSignalButton = createStyledButton("Reproducir Última Señal"); // Botón para reproducir la última señal. [cite: 239]
        Button thoughtButton = createStyledButton("Simulador de Pensamiento"); // Botón para el simulador de pensamiento. [cite: 240]
        Button ltiAnalyzerButton = createStyledButton("Analizador LTI"); // Botón para el analizador LTI. [cite: 240]
        Button zTransformButton = createStyledButton("Transformada Z Inversa"); // Botón para la transformada Z inversa. [cite: 240]

        biorhythmButton.setOnAction(e -> showBiorhythmDialog()); // Asigna acción para mostrar diálogo de biorritmo. [cite: 240]
        fourierButton.setOnAction(e -> generateFourierSignal()); // Asigna acción para generar señal de Fourier. [cite: 241]
        playSignalButton.setOnAction(e -> playSignal()); // Asigna acción para reproducir señal. [cite: 241]
        thoughtButton.setOnAction(e -> openThoughtSimulator()); // Asigna acción para abrir simulador de pensamiento. [cite: 241]
        ltiAnalyzerButton.setOnAction(e -> openLTIAnalyzer()); // Asigna acción para abrir analizador LTI. [cite: 241]
        zTransformButton.setOnAction(e -> openZTransformAnalyzer()); // Asigna acción para abrir analizador de transformada Z inversa. [cite: 241]

        box.getChildren().addAll(biorhythmButton, fourierButton, playSignalButton, // Agrega los botones al VBox. [cite: 242]
                thoughtButton, ltiAnalyzerButton, zTransformButton);
        return box;
    }

    /**
     * Crea un botón con estilos predefinidos y efectos de hover.
     *
     * @param text El texto a mostrar en el botón. [cite: 243]
     * @return Un botón estilizado. [cite: 243]
     */
    private Button createStyledButton(String text) {
        Button button = new Button(text); // Crea un nuevo botón con el texto dado. [cite: 243]
        button.setStyle("-fx-background-color: " + toHex(SECONDARY_COLOR) + "; " + // Color de fondo del botón. [cite: 244]
                "-fx-text-fill: white; " + // Color del texto. [cite: 244]
                "-fx-font-size: 14px; " + // Tamaño de fuente. [cite: 244]
                "-fx-font-weight: bold; " + // Negrita. [cite: 244]
                "-fx-padding: 10 20; " + // Padding interno. [cite: 244]
                "-fx-background-radius: 5;"); // Bordes redondeados. [cite: 245]
        button.setMaxWidth(Double.MAX_VALUE); // El botón se expande al ancho máximo disponible. [cite: 245]
        // Efecto de hover: cambia el color de fondo a PRIMARY_COLOR cuando el mouse entra. [cite: 245, 246]
        button.setOnMouseEntered(e -> button.setStyle("-fx-background-color: " + toHex(PRIMARY_COLOR) + "; " +
                "-fx-text-fill: white; " +
                "-fx-font-size: 14px; " +
                "-fx-font-weight: bold; " +
                "-fx-padding: 10 20; " +
                "-fx-background-radius: 5;"));
        // Efecto de hover: vuelve al color original (SECONDARY_COLOR) cuando el mouse sale. [cite: 246, 247]
        button.setOnMouseExited(e -> button.setStyle("-fx-background-color: " + toHex(SECONDARY_COLOR) + "; " +
                "-fx-text-fill: white; " +
                "-fx-font-size: 14px; " +
                "-fx-font-weight: bold; " +
                "-fx-padding: 10 20; " +
                "-fx-background-radius: 5;"));
        return button; // Retorna el botón estilizado. [cite: 247]
    }

    /**
     * Genera una señal de audio en formato WAV y la guarda en un archivo.
     * Soporta señales senoidales, analógicas complejas y digitales (cuadradas).
     *
     * @param type El tipo de señal a generar ("sine", "analog", "digital"). [cite: 248]
     */
    private void generateSignal(String type) {
        try {
            float sampleRate = 44100; // Frecuencia de muestreo en Hz. [cite: 248]
            int duration = 3; // Duración de la señal en segundos. [cite: 249]
            int numSamples = duration * (int) sampleRate; // Número total de muestras. [cite: 249]
            byte[] audioData = new byte[numSamples * 2]; // Arreglo de bytes para almacenar los datos de audio (2 bytes por muestra para 16 bits). [cite: 249]

            for (int i = 0; i < numSamples; i++) { // Itera sobre cada muestra. [cite: 250]
                double time = i / sampleRate; // Calcula el tiempo para la muestra actual. [cite: 250]
                short sample = 0; // Valor de la muestra actual. [cite: 251]

                switch (type) { // Genera la forma de onda según el tipo especificado. [cite: 251]
                    case "sine":
                        double frequencySine = 800.0; // Frecuencia de la onda senoidal. [cite: 251]
                        // Calcula la muestra para una onda senoidal. [cite: 252]
                        sample = (short) (Math.sin(2.0 * Math.PI * frequencySine * time) * Short.MAX_VALUE);
                        break;
                    case "analog":
                        double freqAnalog1 = 200.0; // Frecuencia componente 1. [cite: 253]
                        double freqAnalog2 = 600.0; // Frecuencia componente 2. [cite: 254]
                        double freqAnalog3 = 1000.0; // Frecuencia componente 3. [cite: 254]
                        // Genera una señal analógica compleja como suma de senoidales. [cite: 254, 255]
                        double amplitudeAnalog =
                                0.6 * Math.sin(2.0 * Math.PI * freqAnalog1 * time) +
                                        0.3 * Math.sin(2.0 * Math.PI * freqAnalog2 * time) +
                                        0.1 * Math.sin(2.0 * Math.PI * freqAnalog3 * time);
                        // Escala la amplitud para evitar clipping. [cite: 256]
                        sample = (short) (amplitudeAnalog * Short.MAX_VALUE * 0.8);
                        break;
                    case "digital":
                        double frequencyDigital = 500.0; // Frecuencia de la onda cuadrada. [cite: 256]
                        // Genera una señal digital (onda cuadrada). [cite: 257]
                        if (Math.sin(2.0 * Math.PI * frequencyDigital * time) > 0) {
                            sample = (short) (Short.MAX_VALUE * 0.7); // Valor positivo para la parte superior de la onda. [cite: 257]
                        } else {
                            sample = (short) (Short.MIN_VALUE * 0.7); // Valor negativo para la parte inferior de la onda. [cite: 258]
                        }
                        break;
                    default:
                        showAlert("Error", "Tipo de señal WAV no reconocido: " + type, Alert.AlertType.ERROR); // Alerta si el tipo no es reconocido. [cite: 260]
                        return;
                }
                // Convierte la muestra short a bytes (little-endian). [cite: 261, 262]
                audioData[2 * i] = (byte) (sample & 0xFF);
                audioData[2 * i + 1] = (byte) ((sample >> 8) & 0xFF);
            }

            AudioFormat format = new AudioFormat(sampleRate, 16, 1, true, false); // Formato de audio (frecuencia, bits, canales, firmado, little-endian). [cite: 263]
            ByteArrayInputStream bais = new ByteArrayInputStream(audioData); // Crea un flujo de entrada de bytes. [cite: 264]
            AudioInputStream audioInputStream = new AudioInputStream(bais, format, numSamples); // Crea un flujo de entrada de audio. [cite: 264]

            // Genera un nombre de archivo único para la señal WAV. [cite: 265]
            currentSignalFile = "signal_" + type + "_" + System.currentTimeMillis() + ".wav";
            File wavFile = new File(currentSignalFile); // Crea un objeto File. [cite: 265]
            AudioSystem.write(audioInputStream, AudioFileFormat.Type.WAVE, wavFile); // Escribe los datos de audio en un archivo WAV. [cite: 265]

            signalListModel.add("WAV: " + type + " - " + wavFile.getName()); // Agrega la señal a la lista de historial. [cite: 266]
            showAlert("Éxito", "Señal WAV '" + wavFile.getName() + "' generada correctamente.", Alert.AlertType.INFORMATION); // Muestra mensaje de éxito. [cite: 267]
        } catch (Exception e) {
            showAlert("Error", "No se pudo generar la señal WAV: " + e.getMessage(), Alert.AlertType.ERROR); // Muestra mensaje de error. [cite: 268]
            e.printStackTrace(); // Imprime la traza de la pila para depuración. [cite: 269]
        }
    }

    /**
     * Genera una señal de onda y la guarda en un archivo CSV.
     * Soporta señales senoidales, cuadradas, triangulares y de diente de sierra.
     *
     * @param type El tipo de señal a generar ("sine", "square", "triangle", "sawtooth"). [cite: 269]
     */
    private void generateCSVSignal(String type) {
        try {
            double sampleRate = 44100; // Frecuencia de muestreo. [cite: 269]
            double duration = 3.0; // Duración en segundos. [cite: 270]
            double frequency = 440.0; // Frecuencia base de la onda. [cite: 270]
            int numSamples = (int) (sampleRate * duration); // Número total de muestras. [cite: 270]
            String fileName = "signal_" + type + "_" + System.currentTimeMillis() + ".csv"; // Nombre de archivo único. [cite: 271]

            FileWriter writer = new FileWriter(fileName); // Crea un escritor de archivos. [cite: 271]
            writer.write("Time,Amplitude\n"); // Escribe el encabezado del CSV. [cite: 271]

            for (int i = 0; i < numSamples; i++) { // Itera sobre cada muestra. [cite: 272]
                double time = i / sampleRate; // Calcula el tiempo para la muestra actual. [cite: 272]
                double amplitude = 0; // Amplitud de la señal en el tiempo actual. [cite: 273]

                switch (type) { // Calcula la amplitud según el tipo de onda. [cite: 273]
                    case "sine":
                        amplitude = Math.sin(2 * Math.PI * frequency * time); // Onda senoidal. [cite: 273]
                        break;
                    case "square":
                        amplitude = Math.signum(Math.sin(2 * Math.PI * frequency * time)); // Onda cuadrada. [cite: 274]
                        break;
                    case "triangle":
                        // Onda triangular. [cite: 275]
                        amplitude = 2 * Math.abs(2 * (time * frequency - Math.floor(time * frequency + 0.5))) - 1;
                        break;
                    case "sawtooth":
                        // Onda de diente de sierra. [cite: 276]
                        amplitude = 2 * (time * frequency - Math.floor(time * frequency + 0.5));
                        break;
                    default:
                        amplitude = 0; // Por defecto, amplitud 0. [cite: 277]
                }
                writer.write(String.format("%.6f,%.6f\n", time, amplitude)); // Escribe el tiempo y la amplitud al CSV. [cite: 278]
            }
            writer.close(); // Cierra el escritor de archivos. [cite: 279]

            signalListModel.add("CSV: " + type + " - " + fileName); // Agrega la señal a la lista de historial. [cite: 280]
            showAlert("Éxito", "Archivo CSV '" + fileName + "' generado correctamente.", Alert.AlertType.INFORMATION); // Muestra mensaje de éxito. [cite: 281]
        } catch (IOException e) {
            showAlert("Error", "No se pudo generar el archivo CSV: " + e.getMessage(), Alert.AlertType.ERROR); // Muestra mensaje de error. [cite: 282]
            e.printStackTrace(); // Imprime la traza de la pila. [cite: 283]
        }
    }

    /**
     * Reproduce la última señal de audio WAV generada.
     * Muestra una alerta si no hay señal o si el archivo no es WAV.
     */
    private void playSignal() {
        try {
            // Verifica si hay una señal generada y si el archivo existe. [cite: 283]
            if (currentSignalFile == null || !new File(currentSignalFile).exists()) {
                showAlert("Error", "No hay señal generada o el archivo no existe.", Alert.AlertType.ERROR);
                return;
            }

            File wavFile = new File(currentSignalFile); // Crea un objeto File de la señal actual. [cite: 284]
            // Verifica si el archivo es un WAV. [cite: 285]
            if (!currentSignalFile.toLowerCase().endsWith(".wav")) {
                showAlert("Advertencia", "La reproducción solo es compatible con archivos WAV. El último archivo generado es CSV.", Alert.AlertType.WARNING);
                return;
            }

            AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(wavFile); // Obtiene el flujo de audio del archivo WAV. [cite: 286]
            Clip clip = AudioSystem.getClip(); // Obtiene un clip de audio. [cite: 287]
            clip.open(audioInputStream); // Abre el clip con el flujo de audio. [cite: 287]
            clip.start(); // Inicia la reproducción. [cite: 287]

            // Muestra una alerta temporal mientras se reproduce la señal. [cite: 287]
            Alert playingAlert = new Alert(Alert.AlertType.INFORMATION);
            playingAlert.setTitle("Reproduciendo");
            playingAlert.setHeaderText(null);
            playingAlert.setContentText("Reproduciendo señal: " + wavFile.getName());
            playingAlert.show();
            // Cierra la alerta después de 2 segundos. [cite: 288]
            PauseTransition pause = new PauseTransition(Duration.seconds(2));
            pause.setOnFinished(event -> playingAlert.hide());
            pause.play();

        } catch (UnsupportedAudioFileException e) {
            showAlert("Error de Audio", "Formato de archivo de audio no soportado: " + e.getMessage(), Alert.AlertType.ERROR); // Error de formato de audio. [cite: 288]
            e.printStackTrace();
        } catch (LineUnavailableException e) {
            showAlert("Error de Audio", "Línea de audio no disponible: " + e.getMessage(), Alert.AlertType.ERROR); // Error de línea de audio. [cite: 289]
            e.printStackTrace();
        } catch (IOException e) {
            showAlert("Error de Archivo", "Error de E/S al reproducir la señal: " + e.getMessage(), Alert.AlertType.ERROR); // Error de E/S. [cite: 290]
            e.printStackTrace();
        } catch (Exception e) {
            showAlert("Error", "Error inesperado al reproducir la señal: " + e.getMessage(), Alert.AlertType.ERROR); // Error inesperado. [cite: 291]
            e.printStackTrace();
        }
    }

    /**
     * Muestra un diálogo para que el usuario ingrese su nombre y fechas de nacimiento/análisis
     * para generar un gráfico de biorritmo.
     */
    private void showBiorhythmDialog() {
        Stage dialog = new Stage(); // Crea un nuevo escenario (ventana) para el diálogo. [cite: 292]
        dialog.setTitle("Generador de Biorritmo"); // Establece el título del diálogo. [cite: 293]

        GridPane grid = new GridPane(); // Contenedor para organizar los elementos del formulario. [cite: 293]
        grid.setPadding(new Insets(20)); // Padding alrededor de la cuadrícula. [cite: 293]
        grid.setVgap(15); // Espacio vertical entre filas. [cite: 293]
        grid.setHgap(15); // Espacio horizontal entre columnas. [cite: 293]
        grid.setStyle("-fx-background-color: " + toHex(CARD_COLOR) + ";"); // Estilo de fondo de la cuadrícula. [cite: 293]

        TextField nameField = new TextField(); // Campo de texto para el nombre. [cite: 294]
        nameField.setPromptText("Nombre completo"); // Texto de sugerencia. [cite: 294]
        DatePicker birthDatePicker = new DatePicker(LocalDate.now().minusYears(30)); // Selector de fecha de nacimiento (por defecto hace 30 años). [cite: 294]
        DatePicker targetDatePicker = new DatePicker(LocalDate.now()); // Selector de fecha de análisis (por defecto hoy). [cite: 294]

        grid.add(createFormLabel("Nombre:"), 0, 0); // Etiqueta para el campo de nombre. [cite: 294]
        grid.add(nameField, 1, 0); // Campo de nombre. [cite: 295]
        grid.add(createFormLabel("Fecha de Nacimiento:"), 0, 1); // Etiqueta para fecha de nacimiento. [cite: 295]
        grid.add(birthDatePicker, 1, 1); // Selector de fecha de nacimiento. [cite: 295]
        grid.add(createFormLabel("Fecha de Análisis:"), 0, 2); // Etiqueta para fecha de análisis. [cite: 295]
        grid.add(targetDatePicker, 1, 2); // Selector de fecha de análisis. [cite: 295]

        Button generateButton = createStyledButton("Generar Biorritmo"); // Botón para generar el biorritmo. [cite: 296]
        generateButton.setOnAction(e -> { // Acción al hacer clic en el botón. [cite: 296]
            if (nameField.getText().isEmpty()) { // Valida que el nombre no esté vacío. [cite: 296]
                showAlert("Error", "Por favor ingrese un nombre.", Alert.AlertType.ERROR);
                return;
            }
            // Valida que ambas fechas estén seleccionadas. [cite: 297]
            if (birthDatePicker.getValue() == null || targetDatePicker.getValue() == null) {
                showAlert("Error", "Por favor seleccione ambas fechas.", Alert.AlertType.ERROR);
                return;
            }
            // Genera el biorritmo y cierra el diálogo. [cite: 297]
            generateBiorhythm(nameField.getText(), birthDatePicker.getValue(), targetDatePicker.getValue());
            dialog.close();
        });

        VBox layout = new VBox(20, grid, generateButton); // Layout principal del diálogo. [cite: 298]
        layout.setAlignment(Pos.CENTER); // Centra los elementos. [cite: 298]
        layout.setPadding(new Insets(20)); // Padding. [cite: 298]
        layout.setStyle("-fx-background-color: " + toHex(BACKGROUND_COLOR) + ";"); // Color de fondo. [cite: 298]

        Scene dialogScene = new Scene(layout, 400, 300); // Crea la escena del diálogo. [cite: 299]
        dialog.setScene(dialogScene); // Establece la escena. [cite: 299]
        dialog.show(); // Muestra el diálogo. [cite: 299]
    }

    /**
     * Crea y devuelve una etiqueta estilizada para formularios.
     *
     * @param text El texto de la etiqueta. [cite: 299]
     * @return Una etiqueta estilizada. [cite: 299]
     */
    private Label createFormLabel(String text) {
        Label label = new Label(text); // Crea una nueva etiqueta. [cite: 300]
        label.setStyle("-fx-font-weight: bold; -fx-text-fill: " + toHex(TEXT_COLOR) + ";"); // Estilo de la etiqueta. [cite: 300]
        return label; // Retorna la etiqueta. [cite: 301]
    }

    /**
     * Genera y muestra un gráfico de biorritmo para un nombre y fechas dados.
     * Calcula los ciclos físico, emocional e intelectual.
     *
     * @param name El nombre de la persona. [cite: 301]
     * @param birthDate La fecha de nacimiento. [cite: 301]
     * @param targetDate La fecha para la cual se centra el análisis. [cite: 301]
     */
    private void generateBiorhythm(String name, LocalDate birthDate, LocalDate targetDate) {
        double physicalPeriod = 23; // Periodo del ciclo físico. [cite: 301]
        double emotionalPeriod = 28; // Periodo del ciclo emocional. [cite: 302]
        double intellectualPeriod = 33; // Periodo del ciclo intelectual. [cite: 302]

        // Series de datos para cada ciclo del biorritmo. [cite: 302, 303]
        XYChart.Series<Number, Number> physicalSeries = new XYChart.Series<>();
        XYChart.Series<Number, Number> emotionalSeries = new XYChart.Series<>();
        XYChart.Series<Number, Number> intellectualSeries = new XYChart.Series<>();

        physicalSeries.setName("Físico"); // Nombre de la serie física. [cite: 303]
        emotionalSeries.setName("Emocional"); // Nombre de la serie emocional. [cite: 303]
        intellectualSeries.setName("Intelectual"); // Nombre de la serie intelectual. [cite: 303]

        // Calcula los valores del biorritmo para un rango de días alrededor de la fecha objetivo. [cite: 303]
        for (int offset = -15; offset <= 15; offset++) {
            LocalDate date = targetDate.plusDays(offset); // Calcula la fecha para el offset actual. [cite: 304]
            long daysSinceBirth = ChronoUnit.DAYS.between(birthDate, date); // Calcula los días desde el nacimiento hasta la fecha actual. [cite: 304]

            // Calcula el valor del ciclo físico (onda senoidal). [cite: 304]
            double physical = Math.sin(2 * Math.PI * daysSinceBirth / physicalPeriod);
            // Calcula el valor del ciclo emocional (onda senoidal). [cite: 305]
            double emotional = Math.sin(2 * Math.PI * daysSinceBirth / emotionalPeriod);
            // Calcula el valor del ciclo intelectual (onda senoidal). [cite: 305]
            double intellectual = Math.sin(2 * Math.PI * daysSinceBirth / intellectualPeriod);

            physicalSeries.getData().add(new XYChart.Data<>(offset, physical)); // Agrega el dato al gráfico físico. [cite: 306]
            emotionalSeries.getData().add(new XYChart.Data<>(offset, emotional)); // Agrega el dato al gráfico emocional. [cite: 306]
            intellectualSeries.getData().add(new XYChart.Data<>(offset, intellectual)); // Agrega el dato al gráfico intelectual. [cite: 306]
        }

        // Crea el gráfico de líneas con las series de biorritmo. [cite: 306]
        LineChart<Number, Number> chart = createChart("Biorritmo de " + name, "Días desde la Fecha de Análisis", "Nivel", physicalSeries, emotionalSeries, intellectualSeries);
        chart.setStyle("-fx-background-color: " + toHex(CARD_COLOR) + ";"); // Estilo de fondo del gráfico. [cite: 307]
        ((NumberAxis)chart.getXAxis()).setForceZeroInRange(false); // No fuerza el eje X a incluir cero. [cite: 307]

        Stage stage = new Stage(); // Crea un nuevo escenario para el gráfico. [cite: 307]
        stage.setTitle("Biorritmo - " + name); // Título de la ventana del gráfico. [cite: 308]
        stage.setScene(new Scene(chart, 800, 600)); // Establece la escena con el gráfico y dimensiones. [cite: 308]
        stage.show(); // Muestra la ventana del gráfico. [cite: 308]
    }

    /**
     * Genera una aproximación de onda cuadrada utilizando la serie de Fourier
     * y la muestra en un gráfico de líneas.
     */
    private void generateFourierSignal() {
        double sampleRate = 1000.0; // Frecuencia de muestreo para la señal. [cite: 308]
        double duration = 1.0; // Duración de la señal en segundos. [cite: 309]
        double fundamentalFreq = 5.0; // Frecuencia fundamental de la onda cuadrada. [cite: 309]
        int numHarmonics = 15; // Número de armónicos impares a incluir en la serie. [cite: 309]
        int numSamples = (int) (sampleRate * duration); // Número total de muestras. [cite: 309]

        XYChart.Series<Number, Number> series = new XYChart.Series<>(); // Serie de datos para el gráfico. [cite: 310]
        series.setName("Serie de Fourier"); // Nombre de la serie. [cite: 310]

        for (int i = 0; i < numSamples; i++) { // Itera sobre cada muestra. [cite: 310]
            double time = i / sampleRate; // Calcula el tiempo para la muestra actual. [cite: 311]
            double amplitude = 0; // Amplitud inicial. [cite: 311]
            for (int n = 1; n <= numHarmonics; n += 2) { // Suma los armónicos impares. [cite: 311]
                amplitude += (1.0 / n) * Math.sin(2 * Math.PI * fundamentalFreq * n * time); // Fórmula de la serie de Fourier para onda cuadrada. [cite: 311]
            }
            amplitude *= (4 / Math.PI); // Escala la amplitud. [cite: 312]
            series.getData().add(new XYChart.Data<>(time, amplitude)); // Agrega el dato al gráfico. [cite: 312]
        }

        // Crea el gráfico de líneas. [cite: 313]
        LineChart<Number, Number> chart = createChart("Aproximación de Onda Cuadrada con Serie de Fourier", "Tiempo (s)", "Amplitud", series);
        chart.setStyle("-fx-background-color: " + toHex(CARD_COLOR) + ";"); // Estilo de fondo del gráfico. [cite: 314]

        Stage stage = new Stage(); // Crea un nuevo escenario para el gráfico. [cite: 314]
        stage.setTitle("Serie de Fourier"); // Título de la ventana del gráfico. [cite: 314]
        stage.setScene(new Scene(chart, 800, 600)); // Establece la escena con el gráfico y dimensiones. [cite: 314]
        stage.show(); // Muestra la ventana. [cite: 315]
    }

    /**
     * Crea un gráfico de líneas genérico con ejes numéricos.
     *
     * @param title El título del gráfico. [cite: 315]
     * @param xAxisLabel La etiqueta del eje X. [cite: 315]
     * @param yAxisLabel La etiqueta del eje Y. [cite: 315]
     * @param series Una o más series de datos para el gráfico. [cite: 315]
     * @return Un objeto LineChart configurado. [cite: 315]
     */
    private LineChart<Number, Number> createChart(String title, String xAxisLabel, String yAxisLabel, XYChart.Series<Number, Number>... series) {
        NumberAxis xAxis = new NumberAxis(); // Eje X numérico. [cite: 315]
        NumberAxis yAxis = new NumberAxis(); // Eje Y numérico. [cite: 316]
        xAxis.setLabel(xAxisLabel); // Establece la etiqueta del eje X. [cite: 316]
        xAxis.setTickLabelFill(TEXT_COLOR); // Color de las etiquetas de los ticks del eje X. [cite: 316]
        yAxis.setLabel(yAxisLabel); // Establece la etiqueta del eje Y. [cite: 316]
        yAxis.setTickLabelFill(TEXT_COLOR); // Color de las etiquetas de los ticks del eje Y. [cite: 316]

        LineChart<Number, Number> chart = new LineChart<>(xAxis, yAxis); // Crea el gráfico de líneas. [cite: 316]
        chart.setTitle(title); // Establece el título del gráfico. [cite: 316]
        chart.setAnimated(false); // Deshabilita las animaciones del gráfico. [cite: 316]
        chart.setCreateSymbols(false); // No muestra símbolos en los puntos de datos. [cite: 317]
        chart.setLegendVisible(series.length > 1); // La leyenda es visible solo si hay más de una serie. [cite: 317]
        chart.setStyle("-fx-font-size: 14px;"); // Tamaño de fuente para el gráfico. [cite: 317]

        for (XYChart.Series<Number, Number> s : series) { // Agrega todas las series al gráfico. [cite: 317]
            chart.getData().add(s); // Añade la serie al gráfico. [cite: 318]
        }

        return chart; // Retorna el gráfico configurado. [cite: 319]
    }

    /**
     * Abre un simulador básico de procesamiento humano.
     * Muestra el flujo de un estímulo, procesamiento y respuesta con una barra de emociones.
     */
    private void openThoughtSimulator() {
        Stage stage = new Stage(); // Crea un nuevo escenario para el simulador. [cite: 319]
        stage.setTitle("Simulador de Procesamiento Humano"); // Título de la ventana. [cite: 320]

        TextField inputField = new TextField(); // Campo de texto para el estímulo. [cite: 320]
        inputField.setPromptText("Ingrese un estímulo (ej: hola, fuego, 2+2)"); // Texto de sugerencia. [cite: 320]
        inputField.setStyle("-fx-font-size: 14px; -fx-padding: 10px;"); // Estilo del campo de entrada. [cite: 320]
        Button processButton = createStyledButton("Procesar Pensamiento"); // Botón para iniciar el procesamiento. [cite: 321]

        Label inputLabel = createProcessLabel("Esperando entrada..."); // Etiqueta para el estado de entrada. [cite: 321]
        Label processLabel = createProcessLabel("Procesamiento inactivo"); // Etiqueta para el estado de procesamiento. [cite: 321]
        Label outputLabel = createProcessLabel("Esperando resultado..."); // Etiqueta para el estado de salida. [cite: 321]

        // Paneles de estado visuales. [cite: 322]
        StackPane inputPanel = createStatusPanel("Entrada", inputLabel);
        StackPane processPanel = createStatusPanel("Procesamiento", processLabel);
        StackPane outputPanel = createStatusPanel("Salida", outputLabel);

        CategoryAxis xAxis = new CategoryAxis(); // Eje X para categorías (emociones). [cite: 322]
        NumberAxis yAxis = new NumberAxis(0, 10, 1); // Eje Y para intensidad numérica (0 a 10). [cite: 323]
        BarChart<String, Number> emotionChart = new BarChart<>(xAxis, yAxis); // Gráfico de barras para emociones. [cite: 323]
        emotionChart.setTitle("Intensidad Emocional"); // Título del gráfico de emociones. [cite: 323]
        emotionChart.setLegendVisible(false); // No muestra leyenda. [cite: 323]
        xAxis.setLabel("Emoción"); // Etiqueta del eje X. [cite: 323]
        yAxis.setLabel("Intensidad"); // Etiqueta del eje Y. [cite: 323]
        emotionChart.setStyle("-fx-background-color: " + toHex(CARD_COLOR) + ";"); // Estilo de fondo del gráfico de emociones. [cite: 324]

        XYChart.Series<String, Number> emotionSeries = new XYChart.Series<>(); // Serie de datos para el gráfico de emociones. [cite: 324]
        emotionChart.getData().add(emotionSeries); // Agrega la serie al gráfico de emociones. [cite: 324]

        processButton.setOnAction(e -> { // Acción al hacer clic en el botón de procesar. [cite: 325]
            emotionSeries.getData().clear(); // Limpia los datos del gráfico de emociones. [cite: 325]
            processThought(inputField.getText().trim().toLowerCase(), // Procesa el estímulo. [cite: 325]
                    inputLabel, processLabel, outputLabel,
                    inputPanel, processPanel, outputPanel,
                    emotionSeries);
        });

        HBox statusBox = new HBox(20, inputPanel, processPanel, outputPanel); // Caja horizontal para los paneles de estado. [cite: 326]
        statusBox.setAlignment(Pos.CENTER); // Centra los paneles. [cite: 326]
        statusBox.setPadding(new Insets(10, 0, 10, 0)); // Padding. [cite: 326]

        VBox root = new VBox(20, // Contenedor principal de la ventana del simulador. [cite: 327]
                new HBox(10, inputField, processButton), // Contenedor para el campo de entrada y botón. [cite: 327]
                statusBox, // Paneles de estado. [cite: 327]
                emotionChart // Gráfico de emociones. [cite: 327]
        );
        root.setPadding(new Insets(20)); // Padding. [cite: 328]
        root.setAlignment(Pos.CENTER); // Centra los elementos. [cite: 328]
        root.setStyle("-fx-background-color: " + toHex(BACKGROUND_COLOR) + ";"); // Color de fondo. [cite: 328]

        stage.setScene(new Scene(root, 800, 500)); // Crea la escena. [cite: 328]
        stage.show(); // Muestra la ventana. [cite: 329]
    }

    /**
     * Crea un panel de estado visual para el simulador de pensamiento.
     *
     * @param title El título del panel. [cite: 329]
     * @param contentLabel La etiqueta que mostrará el contenido/estado dentro del panel. [cite: 329]
     * @return Un StackPane que representa el panel de estado. [cite: 330]
     */
    private StackPane createStatusPanel(String title, Label contentLabel) {
        contentLabel.setFont(Font.font("Arial", 14)); // Establece la fuente y tamaño del contenido. [cite: 329]
        contentLabel.setStyle("-fx-text-fill: " + toHex(TEXT_COLOR) + ";"); // Establece el color del texto del contenido. [cite: 330]
        contentLabel.setAlignment(Pos.CENTER); // Centra el texto del contenido. [cite: 330]

        StackPane panel = new StackPane(); // Crea un StackPane para el panel. [cite: 330]
        panel.setStyle("-fx-background-color: " + toHex(CARD_COLOR) + "; " + // Color de fondo del panel. [cite: 331]
                "-fx-border-color: #ccc; " + // Color del borde. [cite: 331]
                "-fx-border-width: 1px; " + // Ancho del borde. [cite: 331]
                "-fx-background-radius: 10; " + // Bordes redondeados. [cite: 331]
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 5, 0, 0, 2);" // Sombra. [cite: 331]
        );
        panel.setPrefSize(250, 150); // Tamaño preferido del panel. [cite: 332]

        Label titleLabel = new Label(title); // Etiqueta para el título del panel. [cite: 332]
        titleLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 16px; -fx-text-fill: " + toHex(PRIMARY_COLOR) + ";"); // Estilo del título. [cite: 332]

        VBox internalLayout = new VBox(5, titleLabel, contentLabel); // Layout interno para título y contenido. [cite: 333]
        internalLayout.setAlignment(Pos.CENTER); // Centra el contenido interno. [cite: 333]
        internalLayout.setPadding(new Insets(10)); // Padding interno. [cite: 333]

        panel.getChildren().add(internalLayout); // Agrega el layout interno al StackPane. [cite: 333]
        return panel; // Retorna el panel de estado. [cite: 334]
    }

    /**
     * Crea y devuelve una etiqueta estilizada para mostrar el estado del procesamiento.
     *
     * @param text El texto inicial de la etiqueta. [cite: 334]
     * @return Una etiqueta con estilo para el procesamiento. [cite: 334]
     */
    private Label createProcessLabel(String text) {
        Label label = new Label(text); // Crea una nueva etiqueta con el texto. [cite: 334]
        label.setFont(Font.font("Arial", 14)); // Establece la fuente y tamaño. [cite: 335]
        label.setStyle("-fx-text-fill: " + toHex(TEXT_COLOR) + ";"); // Establece el color del texto. [cite: 335]
        label.setWrapText(true); // Permite que el texto se ajuste en varias líneas. [cite: 335]
        label.setTextAlignment(javafx.scene.text.TextAlignment.CENTER); // Alinea el texto al centro. [cite: 335]
        return label; // Retorna la etiqueta. [cite: 336]
    }

    /**
     * Simula el proceso de pensamiento humano en respuesta a un estímulo.
     * Actualiza las etiquetas de estado y el gráfico de emociones con animaciones.
     *
     * @param stimulus El estímulo de entrada. [cite: 336]
     * @param inputLabel Etiqueta para la entrada. [cite: 336]
     * @param processLabel Etiqueta para el procesamiento. [cite: 337]
     * @param outputLabel Etiqueta para la salida. [cite: 337]
     * @param inputPanel Panel visual de entrada. [cite: 337]
     * @param processPanel Panel visual de procesamiento. [cite: 337]
     * @param outputPanel Panel visual de salida. [cite: 337]
     * @param emotionSeries Serie de datos para el gráfico de emociones. [cite: 337]
     */
    private void processThought(String stimulus, Label inputLabel, Label processLabel,
                                Label outputLabel, StackPane inputPanel,
                                StackPane processPanel, StackPane outputPanel,
                                XYChart.Series<String, Number> emotionSeries) {
        if (stimulus.isEmpty()) { // Valida si el estímulo está vacío. [cite: 337]
            showAlert("Advertencia", "Por favor ingrese un estímulo.", Alert.AlertType.WARNING);
            return;
        }

        inputLabel.setText("Procesando: " + stimulus); // Actualiza la etiqueta de entrada. [cite: 338]
        processLabel.setText("Analizando..."); // Actualiza la etiqueta de procesamiento. [cite: 338]
        outputLabel.setText("..."); // Reinicia la etiqueta de salida. [cite: 338]

        // Restablece los estilos de los paneles a su estado predeterminado. [cite: 339, 340]
        inputPanel.setStyle("-fx-background-color: " + toHex(CARD_COLOR) + "; -fx-border-color: #ccc;");
        processPanel.setStyle("-fx-background-color: " + toHex(CARD_COLOR) + "; -fx-border-color: #ccc;");
        outputPanel.setStyle("-fx-background-color: " + toHex(CARD_COLOR) + "; -fx-border-color: #ccc;");

        // Definición de las transiciones secuenciales para simular el flujo de pensamiento.
        PauseTransition step1 = new PauseTransition(Duration.seconds(0.8)); // Pausa antes de que se "reciba" el estímulo. [cite: 340]
        step1.setOnFinished(e -> { // Al finalizar la pausa: [cite: 341]
            inputPanel.setStyle("-fx-background-color: #fffacd; -fx-border-color: #f0c200; -fx-border-width: 2px;"); // Resalta el panel de entrada. [cite: 341]
            inputLabel.setText("Estímulo recibido: " + stimulus); // Actualiza la etiqueta. [cite: 341]
        });

        PauseTransition step2 = new PauseTransition(Duration.seconds(1.2)); // Pausa para la fase de análisis. [cite: 342]
        step2.setOnFinished(e -> { // Al finalizar la pausa: [cite: 342]
            inputPanel.setStyle("-fx-background-color: " + toHex(CARD_COLOR) + "; -fx-border-color: #ccc;"); // Restablece el panel de entrada. [cite: 342]
            processPanel.setStyle("-fx-background-color: #e6e6fa; -fx-border-color: #8a2be2; -fx-border-width: 2px;"); // Resalta el panel de procesamiento. [cite: 342]
            processLabel.setText("Analizando semántica y contexto..."); // Actualiza la etiqueta. [cite: 342]
        });

        PauseTransition step3 = new PauseTransition(Duration.seconds(1.5)); // Pausa para consultar memoria. [cite: 343]
        step3.setOnFinished(e -> { // Al finalizar la pausa: [cite: 343]
            processLabel.setText("Consultando memoria y patrones..."); // Actualiza la etiqueta. [cite: 343]
        });

        PauseTransition step4 = new PauseTransition(Duration.seconds(1.0)); // Pausa para evaluar emociones. [cite: 344]
        step4.setOnFinished(e -> { // Al finalizar la pausa: [cite: 344]
            processLabel.setText("Evaluando emociones y generando respuesta..."); // Actualiza la etiqueta. [cite: 344]
        });

        PauseTransition step5 = new PauseTransition(Duration.seconds(0.8)); // Pausa antes de la salida. [cite: 345]
        step5.setOnFinished(e -> { // Al finalizar la pausa: [cite: 345]
            processPanel.setStyle("-fx-background-color: " + toHex(CARD_COLOR) + "; -fx-border-color: #ccc;"); // Restablece el panel de procesamiento. [cite: 345]
            outputPanel.setStyle("-fx-background-color: #f0f8ff; -fx-border-color: #4682b4; -fx-border-width: 2px;"); // Resalta el panel de salida. [cite: 345]

            String response; // Variable para la respuesta generada.
            String emotion; // Variable para la emoción detectada.
            int intensity; // Variable para la intensidad emocional.
            String panelColor; // Color del panel de salida según la emoción.

            // Lógica para determinar la respuesta, emoción e intensidad basada en el estímulo. [cite: 346, 347, 348, 349, 350, 351, 352, 353]
            if (stimulus.contains("fuego") || stimulus.contains("peligro") || stimulus.contains("alarma") || stimulus.contains("ayuda")) {
                response = "¡Alerta! Peligro inminente detectado. Activar protocolos de seguridad.";
                emotion = "Miedo/Alerta";
                intensity = 9;
                panelColor = "#ffcccc";
            } else if (stimulus.contains("amor") || stimulus.contains("feliz") || stimulus.contains("alegria") || stimulus.contains("felicidad")) {
                response = "Emoción positiva de alegría o afecto reconocida. Respondiendo con cordialidad.";
                emotion = "Felicidad";
                intensity = 8;
                panelColor = "#ccffcc";
            } else if (stimulus.matches(".*\\d+[\\+\\-\\*\\/].*\\d+.*") || stimulus.contains("calcula") || stimulus.contains("suma") || stimulus.contains("resta")) {
                response = "Procesamiento lógico/matemático activado. Calculando la operación.";
                emotion = "Concentración";
                intensity = 7;
                panelColor = "#ffffcc";
            } else if (stimulus.contains("hola") || stimulus.contains("saludo") || stimulus.contains("gracias") || stimulus.contains("adios")) {
                response = "Interacción social básica reconocida. Respondiendo amablemente.";
                emotion = "Sociabilidad";
                intensity = 6;
                panelColor = "#cceeff";
            } else if (stimulus.contains("triste") || stimulus.contains("llorar") || stimulus.contains("deprimido") || stimulus.contains("dolor")) {
                response = "Emoción negativa de tristeza o dolor detectada. Ofreciendo apoyo.";
                emotion = "Tristeza/Empatía";
                intensity = 7;
                panelColor = "#ccccff";
            } else if (stimulus.contains("duda") || stimulus.contains("pregunta") || stimulus.contains("incertidumbre")) {
                response = "Señal de incertidumbre o pregunta recibida. Buscando información.";
                emotion = "Curiosidad";
                intensity = 5;
                panelColor = "#ffebcd";
            } else {
                response = "Estímulo reconocido como neutro o desconocido. Procesamiento estándar.";
                emotion = "Neutral";
                intensity = 3;
                panelColor = "#f0f0f0";
            }

            outputLabel.setText(response); // Muestra la respuesta en la etiqueta de salida. [cite: 353]
            outputPanel.setStyle("-fx-background-color: " + panelColor + "; -fx-border-color: #ccc;"); // Cambia el color del panel de salida. [cite: 354]
            processLabel.setText("Procesamiento completado."); // Actualiza el estado de procesamiento. [cite: 354]

            emotionSeries.getData().add(new XYChart.Data<>(emotion, intensity)); // Agrega la emoción y su intensidad al gráfico. [cite: 354]
        });

        SequentialTransition process = new SequentialTransition(step1, step2, step3, step4, step5); // Crea una secuencia de transiciones. [cite: 355]
        process.play(); // Inicia la secuencia de animaciones. [cite: 355]
    }

    /**
     * Muestra una alerta al usuario.
     *
     * @param title El título de la alerta. [cite: 356]
     * @param message El mensaje a mostrar en la alerta. [cite: 356]
     * @param type El tipo de alerta (INFORMACIÓN, ERROR, ADVERTENCIA, etc.). [cite: 356]
     */
    private void showAlert(String title, String message, Alert.AlertType type) {
        Alert alert = new Alert(type); // Crea una nueva alerta del tipo especificado. [cite: 356]
        alert.setTitle(title); // Establece el título de la alerta. [cite: 357]
        alert.setHeaderText(null); // No hay encabezado. [cite: 357]
        alert.setContentText(message); // Establece el contenido del mensaje. [cite: 357]
        alert.showAndWait(); // Muestra la alerta y espera a que el usuario la cierre. [cite: 357]
    }

    /**
     * Convierte un objeto Color de JavaFX a su representación hexadecimal.
     *
     * @param color El objeto Color a convertir. [cite: 357]
     * @return Una cadena que representa el color en formato hexadecimal (ej. "#RRGGBB"). [cite: 357]
     */
    private String toHex(Color color) {
        return String.format("#%02X%02X%02X",
                (int) (color.getRed() * 255),
                (int) (color.getGreen() * 255),
                (int) (color.getBlue() * 255)); // Convierte los componentes RGB a hexadecimal. [cite: 358]
    }

    /**
     * Abre una nueva ventana para el analizador de Sistemas Lineales Invariantes en el Tiempo (LTI)
     * utilizando la Transformada de Fourier de Tiempo Discreto (TFDT).
     */
    private void openLTIAnalyzer() {
        Stage ltiStage = new Stage(); // Crea un nuevo escenario para el analizador LTI. [cite: 358]
        ltiStage.setTitle("Análisis LTI con TFDT"); // Establece el título de la ventana. [cite: 359]

        Button selectFileButton = createStyledButton("Seleccionar archivo CSV de h[n]"); // Botón para seleccionar el archivo de respuesta impulsional. [cite: 359]
        Label fileNameLabel = new Label("Ningún archivo seleccionado."); // Etiqueta para mostrar el nombre del archivo seleccionado. [cite: 359]
        fileNameLabel.setTextFill(TEXT_COLOR); // Color del texto de la etiqueta. [cite: 359]

        // Gráficos para la magnitud y fase de la respuesta en frecuencia. [cite: 360, 361]
        LineChart<Number, Number> magnitudeChart = createChart("Magnitud de H[e^jω]", "Frecuencia Normalizada (ω/π)", "Magnitud");
        LineChart<Number, Number> phaseChart = createChart("Fase de H[e^jω]", "Frecuencia Normalizada (ω/π)", "Fase (radianes)");

        VBox chartContainer = new VBox(20, magnitudeChart, phaseChart); // Contenedor para los gráficos. [cite: 361]
        chartContainer.setAlignment(Pos.CENTER); // Centra los gráficos. [cite: 361]
        chartContainer.setPadding(new Insets(10)); // Padding. [cite: 362]
        chartContainer.setStyle("-fx-background-color: " + toHex(CARD_COLOR) + ";"); // Estilo de fondo. [cite: 362]
        HBox.setHgrow(chartContainer, Priority.ALWAYS); // Hace que el contenedor de gráficos se expanda. [cite: 362]

        VBox ltiRoot = new VBox(20); // Contenedor raíz de la ventana LTI. [cite: 362]
        ltiRoot.setPadding(new Insets(20)); // Padding. [cite: 363]
        ltiRoot.setStyle("-fx-background-color: " + toHex(BACKGROUND_COLOR) + ";"); // Color de fondo. [cite: 363]
        ltiRoot.setAlignment(Pos.TOP_CENTER); // Alinea el contenido en la parte superior central. [cite: 363]

        HBox fileSelectionBox = new HBox(10, selectFileButton, fileNameLabel); // Caja para la selección de archivo. [cite: 363]
        fileSelectionBox.setAlignment(Pos.CENTER_LEFT); // Alinea a la izquierda. [cite: 363]

        ltiRoot.getChildren().addAll(fileSelectionBox, chartContainer); // Agrega la selección de archivo y los gráficos. [cite: 364]

        selectFileButton.setOnAction(e -> { // Acción al hacer clic en el botón de seleccionar archivo. [cite: 364]
            FileChooser fileChooser = new FileChooser(); // Crea un selector de archivos. [cite: 364]
            fileChooser.setTitle("Seleccionar archivo CSV de la respuesta impulsional h[n]"); // Título del selector. [cite: 364]
            fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Archivos CSV", "*.csv")); // Filtro para archivos CSV. [cite: 364]
            File selectedFile = fileChooser.showOpenDialog(ltiStage); // Muestra el diálogo y obtiene el archivo seleccionado. [cite: 364]
            if (selectedFile != null) { // Si se selecciona un archivo: [cite: 364]
                fileNameLabel.setText("Archivo seleccionado: " + selectedFile.getName()); // Muestra el nombre del archivo. [cite: 365]
                // Actualmente, la TFDT es simulada y no lee el archivo. [cite: 365]
                simulateLTIDFT(magnitudeChart, phaseChart);
            }
        });

        Scene ltiScene = new Scene(ltiRoot, 900, 700); // Crea la escena. [cite: 366]
        ltiStage.setScene(ltiScene); // Establece la escena. [cite: 366]
        ltiStage.show(); // Muestra la ventana. [cite: 366]
    }

    /**
     * Simula la Transformada de Fourier de Tiempo Discreto (TFDT) de un sistema LTI
     * y grafica su magnitud y fase.
     * NOTA: Esta implementación usa datos de ejemplo fijos para la TFDT.
     *
     * @param magnitudeChart El gráfico para la magnitud. [cite: 366]
     * @param phaseChart El gráfico para la fase. [cite: 367]
     */
    private void simulateLTIDFT(LineChart<Number, Number> magnitudeChart, LineChart<Number, Number> phaseChart) {
        magnitudeChart.getData().clear(); // Limpia los datos del gráfico de magnitud. [cite: 366]
        phaseChart.getData().clear(); // Limpia los datos del gráfico de fase. [cite: 367]

        XYChart.Series<Number, Number> magSeries = new XYChart.Series<>(); // Serie para la magnitud. [cite: 367]
        magSeries.setName("Magnitud"); // Nombre de la serie. [cite: 367]
        XYChart.Series<Number, Number> phaseSeries = new XYChart.Series<>(); // Serie para la fase. [cite: 367]
        phaseSeries.setName("Fase"); // Nombre de la serie. [cite: 367]

        for (int i = 0; i <= N_DFT / 2; i++) { // Itera hasta la mitad de N_DFT (frecuencias positivas). [cite: 368]
            double normalizedFrequency = (double) i / (N_DFT / 2); // Frecuencia normalizada de 0 a 1. [cite: 368]
            double w = normalizedFrequency * Math.PI; // Frecuencia angular (0 a pi). [cite: 369]

            // Estos cálculos de magnitud y fase son ejemplos o placeholders. [cite: 369, 370, 371]
            double a = 0.5; // Coeficiente de ejemplo. [cite: 369]
            double magnitude = 1.0 / Math.sqrt(1 + a*a - 2 * a * Math.cos(w)); // Fórmula de magnitud (ejemplo). [cite: 370]
            double phase = -Math.atan2(a * Math.sin(w), 1 - a * Math.cos(w)); // Fórmula de fase (ejemplo). [cite: 371]

            // Bloque de código para generar una "respuesta de frecuencia" de ejemplo. [cite: 372, 373, 374, 375]
            // Esto sobrescribe los cálculos anteriores y simula una respuesta de filtro pasa-bajos irregular.
            if (normalizedFrequency < 0.2) {
                magnitude = 1.0;
            } else if (normalizedFrequency < 0.5) {
                magnitude = 1.0 - (normalizedFrequency - 0.2) * 2;
            } else {
                magnitude = 0.4 - normalizedFrequency * 0.4;
            }
            if (magnitude < 0) magnitude = 0; // Asegura que la magnitud no sea negativa. [cite: 375]
            phase = -normalizedFrequency * Math.PI; // Simula una fase lineal. [cite: 376]

            magSeries.getData().add(new XYChart.Data<>(normalizedFrequency, magnitude)); // Agrega el dato de magnitud. [cite: 376]
            phaseSeries.getData().add(new XYChart.Data<>(normalizedFrequency, phase)); // Agrega el dato de fase. [cite: 376]
        }

        magnitudeChart.getData().add(magSeries); // Agrega la serie de magnitud al gráfico. [cite: 377]
        phaseChart.getData().add(phaseSeries); // Agrega la serie de fase al gráfico. [cite: 377]

        showAlert("Información", "Datos de ejemplo para la TFDT cargados. La implementación real requeriría leer un archivo h[n] y calcular la TFDT.", Alert.AlertType.INFORMATION); // Alerta informativa. [cite: 377]
    }

    // ================================= TRANSFORMADA Z INVERSA =================================
    /**
     * Abre una nueva ventana para el analizador de Transformada Z Inversa.
     * Permite cargar una secuencia de coeficientes desde un archivo CSV y graficarla.
     */
    private void openZTransformAnalyzer() {
        Stage zStage = new Stage(); // Crea un nuevo escenario para el analizador Z. [cite: 378]
        zStage.setTitle("Transformada Z Inversa"); // Título de la ventana. [cite: 379]

        BorderPane root = new BorderPane(); // Contenedor principal de la ventana. [cite: 379]
        root.setStyle("-fx-background-color: " + toHex(BACKGROUND_COLOR) + ";"); // Color de fondo. [cite: 379]

        Button loadButton = createStyledButton("Cargar archivo CSV"); // Botón para cargar el archivo CSV. [cite: 379]
        Label infoLabel = new Label("Seleccione un archivo CSV con los coeficientes"); // Etiqueta informativa. [cite: 380]
        infoLabel.setStyle("-fx-text-fill: " + toHex(TEXT_COLOR) + ";"); // Estilo del texto de la etiqueta. [cite: 380]

        VBox topPanel = new VBox(10, loadButton, infoLabel); // Panel superior con botón y etiqueta. [cite: 381]
        topPanel.setPadding(new Insets(15)); // Padding. [cite: 381]
        topPanel.setAlignment(Pos.CENTER); // Centra los elementos. [cite: 381]
        root.setTop(topPanel); // Coloca el panel superior en la parte superior del BorderPane. [cite: 381]

        NumberAxis xAxis = new NumberAxis(); // Eje X numérico. [cite: 381]
        NumberAxis yAxis = new NumberAxis(); // Eje Y numérico. [cite: 382]
        LineChart<Number, Number> chart = new LineChart<>(xAxis, yAxis); // Gráfico de líneas para la secuencia. [cite: 382]
        chart.setTitle("Secuencia en el dominio del tiempo"); // Título del gráfico. [cite: 382]
        chart.setLegendVisible(false); // No muestra leyenda. [cite: 382]
        chart.setStyle("-fx-background-color: " + toHex(CARD_COLOR) + ";"); // Estilo de fondo del gráfico. [cite: 383]
        root.setCenter(chart); // Coloca el gráfico en el centro del BorderPane. [cite: 383]

        loadButton.setOnAction(e -> { // Acción al hacer clic en el botón de cargar. [cite: 383]
            FileChooser fileChooser = new FileChooser(); // Crea un selector de archivos. [cite: 383]
            fileChooser.setTitle("Seleccionar archivo con coeficientes"); // Título del selector. [cite: 383]
            fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("CSV Files", "*.csv")); // Filtro para archivos CSV. [cite: 383]
            File file = fileChooser.showOpenDialog(zStage); // Muestra el diálogo y obtiene el archivo. [cite: 383]

            if (file != null) { // Si se selecciona un archivo: [cite: 384]
                List<Double> sequence = readSequenceFromFile(file); // Lee la secuencia desde el archivo. [cite: 384]
                plotZTransformSequence(chart, sequence); // Grafica la secuencia. [cite: 384]
                infoLabel.setText("Archivo cargado: " + file.getName()); // Actualiza la etiqueta con el nombre del archivo. [cite: 384]
            }
        });

        Scene scene = new Scene(root, 800, 600); // Crea la escena. [cite: 385]
        zStage.setScene(scene); // Establece la escena. [cite: 385]
        zStage.show(); // Muestra la ventana. [cite: 385]
    }

    /**
     * Lee una secuencia de números (coeficientes) desde la primera línea de un archivo CSV.
     * Los números deben estar separados por comas.
     *
     * @param file El archivo CSV a leer. [cite: 385]
     * @return Una lista de valores Double leídos del archivo. [cite: 386]
     */
    private List<Double> readSequenceFromFile(File file) {
        List<Double> data = new ArrayList<>(); // Lista para almacenar los datos. [cite: 386]
        try (BufferedReader br = new BufferedReader(new FileReader(file))) { // Abre un BufferedReader para leer el archivo. [cite: 386]
            String line = br.readLine(); // Lee la primera línea del archivo. [cite: 386]
            if (line != null) { // Si la línea no es nula: [cite: 387]
                String[] tokens = line.split(","); // Divide la línea por comas para obtener los tokens. [cite: 387]
                for (String token : tokens) { // Itera sobre cada token. [cite: 387]
                    data.add(Double.parseDouble(token.trim())); // Convierte el token a Double y lo agrega a la lista. [cite: 388]
                }
            }
        } catch (Exception ex) {
            showAlert("Error", "No se pudo leer el archivo: " + ex.getMessage(), Alert.AlertType.ERROR); // Muestra error si no se puede leer el archivo. [cite: 388]
            ex.printStackTrace(); // Imprime la traza de la pila. [cite: 389]
        }
        return data; // Retorna la lista de datos. [cite: 390]
    }

    /**
     * Grafica una secuencia de números en un LineChart.
     *
     * @param chart El LineChart donde se graficará la secuencia. [cite: 390]
     * @param sequence La lista de números a graficar. [cite: 390]
     */
    private void plotZTransformSequence(LineChart<Number, Number> chart, List<Double> sequence) {
        chart.getData().clear(); // Limpia los datos existentes del gráfico. [cite: 390]
        XYChart.Series<Number, Number> series = new XYChart.Series<>(); // Crea una nueva serie de datos. [cite: 391]
        series.setName("x[n]"); // Establece el nombre de la serie. [cite: 391]

        for (int i = 0; i < sequence.size(); i++) { // Itera sobre la secuencia. [cite: 391]
            series.getData().add(new XYChart.Data<>(i, sequence.get(i))); // Agrega cada punto (índice, valor) a la serie. [cite: 392]
        }

        chart.getData().add(series); // Agrega la serie de datos al gráfico. [cite: 392]
    }
}