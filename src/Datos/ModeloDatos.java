package Datos;

import java.util.HashMap;

import Logica.Operario;

public class ModeloDatos {
	
	HashMap<String, Operario> mapaOperarios;
	
	public ModeloDatos() {
		mapaOperarios = new HashMap<String, Operario>();
	}
	
	public String RegistrarOperario (Operario op) {
		
		if(mapaOperarios.containsKey(op.getDocumento())== false) {
			mapaOperarios.put(op.getDocumento(), op);
			return "si";
		}else {
			return"no";
		}
		
		
	}
	
	public Operario ConsultarOperarioPorDocumento(String documento) {
		
		Operario operaTemporal = null;
		
		if(mapaOperarios.containsKey(documento)) {
			operaTemporal=mapaOperarios.get(documento);
			System.out.println(mapaOperarios.get(documento));
		
		}
		return operaTemporal;
	}
	
	public void ConsultarOperarioLista() {
		System.out.println("<<<<<<<<<<< LISTA OPERADORES>>>>>>>>>>");
		System.out.println();
		
		for(Operario op : mapaOperarios.values()) {
			System.out.println(op);
		}
	}
	
	public void ActualizarOperario() {

   }
	
	public void eliminarOperario() {
		
		
	}
}
