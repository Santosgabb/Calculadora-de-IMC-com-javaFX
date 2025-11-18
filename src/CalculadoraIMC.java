

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class CalculadoraIMC extends Application {

	@Override
	public void start(Stage palco) throws Exception {
	
		//onde fica a mensagem 
		Label etiPeso = new Label("Peso:");
		Label etiAltura = new Label("Altura:");
		
		//campo de texto que recebe entrada de dados:
		TextField campoPeso = new TextField();
		campoPeso.setPromptText("Peso em kg");
		TextField campoAltura = new TextField();
		campoAltura.setPromptText("Altura em metros");

		
		//label para resultado
		Label etiResultado = new Label();
	
		
		//botão que calcula o IMC
		Button btnCalcular= new Button("Calcular IMC");
		
		//evento do botão
		btnCalcular.setOnAction(e -> {
			try {	
				//converte o que vem de  . ou , e converte para double 
			double peso = Double.parseDouble(campoPeso.getText().replace(',', '.'));
			double altura = Double.parseDouble(campoAltura.getText().replace(',', '.'));
			
			//calculo
			double imc = peso/(altura * altura);
			etiResultado.setText(String.format("Seu IMC é: %.2f",imc));
				//capturando possivel erro
			}catch(NumberFormatException ex) {
			etiResultado.setText("Insira numeros validos para peso e altura");	
			}
			});
	//Layout vertical
		VBox layout = new VBox(10, etiPeso,campoPeso,etiAltura,campoAltura,btnCalcular,etiResultado);
		layout.setPadding(new Insets(10));//espaço nas bordas
		layout.setAlignment(Pos.CENTER);
		
		//cena e palco
		Scene cena = new Scene(layout,350,250);
		palco.setTitle("Calculadora de IMC:");//titulo
		palco.setScene(cena);
		palco.show();//exibe
		
	}

	public static void main(String[] args) {
		launch(args);
	}

}
