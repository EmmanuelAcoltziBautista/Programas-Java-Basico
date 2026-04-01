public class EEDT{
	

//valores


	protected double PI=3.141592653589793;
	protected double e=2.718281828459045;


//Potencias

	private float BASE;
	private float EXPONENTE;
	private float resultado=1;
	public float Potencia(float base,float exponente){
	this.BASE=base;
	this.EXPONENTE=exponente;
	for(int i=1;i<=EXPONENTE;i++){
	resultado=(resultado*BASE);
	}
	return resultado;
	}

//multiplicacion

	private float n1;
	private float n2;
	private float multiplicacion;
	public float Multiplicacion(float n1,float n2){
	this.n1=n1;
	this.n2=n2;
	if(n2>0){
	for(int i=1;i<=n2;i+=1){
	multiplicacion=(multiplicacion+n1);
	}}
	else if(n2<0){
	for(int i=-1;i>=n2;i--){
	multiplicacion=(multiplicacion+n1);
	}
	}
	return multiplicacion;
	}
	
//absoluto

	private float Valor1;
	private float resultadoAbsoluto;
	public float VAbsoluto(float resultadoAbsoluto){
	this.Valor1=resultadoAbsoluto;

	if(n1>0){
	resultadoAbsoluto=Valor1;
	}else if(n2<0){
	resultadoAbsoluto=Valor1*-1;
	}
	return resultadoAbsoluto;
	}



}
