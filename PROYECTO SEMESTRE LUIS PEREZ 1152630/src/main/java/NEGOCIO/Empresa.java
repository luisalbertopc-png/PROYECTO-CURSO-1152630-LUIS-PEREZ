/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package NEGOCIO;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.TreeSet;

/**
 *
 * @author luisa
 */
public class Empresa {
private TreeSet<Bus> myBuses;
private ArrayList<Tiquete> myTiquetes;
private int numeroRuta=1;
private int numerosalidas=0;
private ArrayList<Cliente> myClientes;
private ArrayList<Usuario> myUsuarios;
private ArrayList<Ruta> myRutas;
private ArrayList<Salida> mySalidas;
private Float cajainicial=0f;
private Float venta=0f;
private Float reembolso=0f;
private static final String NORMAL = "NORMAL";
private static final String EJECUTIVO = "EJECUTIVO";
private static final String DISPONIBLE = "DISPONIBLE";
private static final String MANTENIMIENTO = "MANTENIMIENTO";
private static final String PROGRAMADA = "PROGRAMADA";
private static final String CANCELADA = "CANCELADA";
private static final String VIGENTE = "VIGENTE";


//REVISAR TODA LA ESTRUCTURA BAJO LAS BUENAS PRACTICAS EN DECLARACION:CLASE  HASTA ATRIBUTO
    public Empresa() {
myBuses=new TreeSet<>();
myTiquetes=new ArrayList<>();
myClientes=new ArrayList<>();
myUsuarios=new ArrayList<>();
myRutas=new ArrayList<>();
mySalidas=new ArrayList<>();
cargarBusesBase();
cargarRutasBase();
cargarSalidasBase();

    }

    private void cargarBusesBase(){
    myBuses.add(new Bus("NORMAL","KAA-101","Cucuta"));
    myBuses.add(new Bus("EJECUTIVO","KBB-202","Cucuta"));
    myBuses.add(new Bus("NORMAL","KCC-303","Cucuta"));
    myBuses.add(new Bus("EJECUTIVO","KDD-404","Cucuta"));
    myBuses.add(new Bus("NORMAL","KEE-505","Cucuta"));
    buscarBus("KEE-505").setEstado("MANTENIMIENTO");
    myBuses.add(new Bus("NORMAL","KFF-606","Cucuta"));
    }
    
    private void cargarRutasBase(){
    myRutas.add(new Ruta("Cucuta","Bucaramanga",numeroRuta++,   80000f));
    myRutas.add(new Ruta("Cucuta","Bogota",numeroRuta++,160000f));
    myRutas.add(new Ruta("Cucuta","Medellin",numeroRuta++,180000f));
    myRutas.add(new Ruta("Cucuta","Cartagena",numeroRuta++,220000f));
    }
    
    private void cargarSalidasBase(){
    crearSalida(LocalDate.of(2026, 3, 15),"6","KAA-101","R1");
    crearSalida(LocalDate.of(2026, 3, 15),"14","KBB-202","R1");
    crearSalida(LocalDate.of(2026, 3, 16),"7","KCC-303","R2");
    crearSalida(LocalDate.of(2026, 3, 16),"20","KDD-404","R2");
    crearSalida(LocalDate.of(2026, 3, 17),"5.5","KFF-606","R3");
    crearSalida(LocalDate.of(2026, 3, 17),"18","KAA-101","R3");
    crearSalida(LocalDate.of(2026, 3, 18),"6.5","KCC-303","R4");
    crearSalida(LocalDate.of(2026, 3, 18),"19","KBB-202","R4");
    }
    
    
    public String crearBus(String tipo,String placa, String localizacion) {
        if (existeBus(placa)){
                return "PLACA YA EXISTE EN OTRO BUS";
            }
        this.myBuses.add(new Bus(tipo,placa,localizacion));
        return "BUS CREADO CORRECTAMENTE";
    }

    public String crearCliente(String cedula, String nombre,String correo){
            if (correo.contains("@gmail.com")){
             
                if (existeCliente(cedula)) {
                    return "CEDULA YA EXISTE EN OTRA PERSONA";
                }
        
                this.myClientes.add(new Cliente(cedula,nombre,correo));
                return "PERSONA CREADA CORRECTAMENTE";
            }
            return "CORREO NO VALIDO";
    }
    public String crearRuta(String origen,String destino,String precio){
            if (existeRuta(destino)) {
                return "Destino o numero de ruta ya existentes";}
        numeroRuta=numeroRuta+1;
        myRutas.add(new Ruta(origen,destino,numeroRuta,Float.parseFloat(precio)));
        return "Ruta creada correctamente";
    }
    
    public String crearSalida(LocalDate salida,String hora,String placabus,String idruta){
        Bus b=buscarBus(placabus);
        Ruta r=buscarRutaPorCodigo(idruta);
        if (Float.parseFloat(hora)>24||Float.parseFloat(hora)<0) {
            return "Hora no es correcta";
        }
            if (existeBus(placabus)&&existeRutaPorCodigo(idruta)) {
                    if (busDisponible(salida,b)) {
                        return "BUS EN OTRA SALIDA PARA LA MISMA FECHA";
                    }
                        if (b.getEstado().equalsIgnoreCase("MANTENIMIENTO")){
                            return "Bus no disponible";
                        }
                        numerosalidas++;
                        mySalidas.add(new Salida(salida,Float.parseFloat(hora),b,r,numerosalidas));
                        return "Salida creada correctamente";   
        }
        return "Verificar datos";
    }
            
    private Cliente buscarCliente(String cedula){
        for (Cliente c:myClientes){
            
        
            if (c.getcedula().equalsIgnoreCase(cedula)){
                return c;
            }
        }
        return null;
    }  
            
    private Bus buscarBus(String placa){
        for (Bus b:myBuses){
            if (b.getPlaca().equalsIgnoreCase(placa)){
                return b;
            }
        }
        return null;
    }
    
    private Ruta buscarRuta(String destino){
        for (Ruta r:myRutas){
            if (r.getdestino().equalsIgnoreCase(destino)) {
              return r;
            }
        }
        return null;
    }
    
    private Ruta buscarRutaPorCodigo(String codigo){
        for (Ruta r:myRutas){
            if (r.getCodigo().equalsIgnoreCase(codigo)) {
              return r;
            }
        }
        return null;
    }
    
    private Salida buscarSalida(int numerosalida){
        for (Salida s:mySalidas){
            if (s.getIdsalida()==numerosalida&&s.getEstado().equalsIgnoreCase("PROGRAMADA")) {
                return s;
            }
        }
        return null;
    }
    
    private boolean existeBus(String placa){
        if (buscarBus(placa)!=null){
            return true;
        }
        return false;
    }
    
    private boolean existeCliente(String cedula){
        if (buscarCliente(cedula)!=null){
            return true;
        }
        return false;
    }
    
    private boolean existeRuta(String destino){
        for (Ruta r:myRutas){
            if (r.getdestino().equalsIgnoreCase(destino)) {
                return true;
            }
        }
        return false;
    }
    
        private boolean existeRutaPorCodigo(String codigo){
        for (Ruta r:myRutas){
            if (r.getCodigo().equalsIgnoreCase(codigo)) {
                return true;
            }
        }
        return false;
    }
    
    private boolean busDisponible(LocalDate fecha,Bus bus){
        for (Salida s:mySalidas){
            if (s.verificarFecha(fecha)&&s.getMyBus()==bus) {
                return true;
            }
        }
        return false;
    }
    
    private String listarSalidasRutaa(Ruta r){
       String cad=" ";
        for (Salida s:mySalidas){
        if (s.getMyRuta()==r){
        cad=cad+"\n"+s.toString();
        }
        }
        return cad;
    }
    
    private ArrayList<Salida> listarSalidaspor(Ruta r){
       ArrayList<Salida> salidas=new ArrayList<>();
        for (Salida s:mySalidas){
        if (s.getMyRuta()==r){
        salidas.add(s);
        }
        }
        return salidas;
    }
    
    private int busesNormalesRuta(Ruta r){
        int buses=0;
        for (Salida s:listarSalidaspor(r) ){
            if (s.getMyBus().getTipo().equalsIgnoreCase(NORMAL)) {
                buses++;
            }
        }
        return buses;
    }
    
    private int busesEjecutivosRuta(Ruta r){
        int buses=0;
        for (Salida s:listarSalidaspor(r) ){
            if (s.getMyBus().getTipo().equalsIgnoreCase(EJECUTIVO)) {
                buses++;
            }
        }
        return buses;
    }
    
    private int busMayorProgramacion(Ruta r,Bus b){
        int maxprogram=0;
        for (Salida s:mySalidas){
            if (s.getMyBus()==b&&s.getMyRuta()==r) {
                maxprogram++;
            }
        }
        return maxprogram;
    }
    
    public String listadoRuta(String destino){
    String cad;
    Ruta r=buscarRuta(destino);
        if (r!=null) {
        cad=r.toString();
        cad=cad+listarSalidasRutaa(r);
        int maxbuses=0;
        String maxString=" ";
        for (Bus b:myBuses){
            
            if (busMayorProgramacion(r, b)>maxbuses) {
                maxbuses=busMayorProgramacion(r, b);
                maxString=b.getPlaca();
            }
        }
        cad=cad+"\n"+"Bus con mayor programacion: "+maxString+" Buses tipo normal: "+busesNormalesRuta(r)+" Buses tipo ejecutivo: "+busesEjecutivosRuta(r);       
        return cad;
        }
    
    return " Ruta no existe";
    }
    
    
    public ArrayList<String> contatenarDestinoRutas(){
    ArrayList<String> mydestinos = new ArrayList<>();
    for (Ruta r:myRutas){
    mydestinos.add(r.getdestino());
    }
        return mydestinos;
    
    }
    
    public String listarSalidas(LocalDate dia){
    String cad=" ";
    for (Salida s:mySalidas){
        if (s.getFechaSalida().equals(dia)) {
        cad=cad+"\n"+s.toString();
        }
    }
    if (cad.equalsIgnoreCase(" ")) {
        return "No hay salidas para el dia seleccionado";
    }
    return cad;
    }

    private void ponerBusesOcupados(LocalDate dia){
    for (Salida s:mySalidas) {
        s.verificarFecha(dia);
        }
    }
    
    public String listarBuses(LocalDate dia){
        String cad=" ";
        ponerBusesOcupados(dia);
        for (Bus b:myBuses){
            cad=cad+b.toString();
        }
        return cad;
    }
    
    public String busesDisponibles(LocalDate dia){
        String cad=" ";
        ponerBusesOcupados(dia);
        for (Bus b:myBuses){
            if (b.getEstado().equalsIgnoreCase("DISPONIBLE")){
            cad=cad+b.toString();
        }}
        return cad;
    }   
    
    public String abrirCaja(String montos){
        Float monto=Float.parseFloat(montos);
        this.cajainicial=monto;
        this.venta=0f;
        this.reembolso=0f;
        return "Caja abierta con $"+this.cajainicial;
    }
    
    private int asientoClienteSalida(String cedula,Salida s){
        int cat=0;
        for (Tiquete t:myTiquetes){
            if (t.getSalida()==s&&t.getMyCliente().getcedula().equalsIgnoreCase(cedula)&&t.getEstado().equalsIgnoreCase("VIGENTE")) {
                cat++;
            }
        }
            return cat;
    }
    public String venderTiquete(int idSalida, String cedula,int numeroAsiento){
    Salida s=buscarSalida(idSalida);
        if (s==null){
        return "Salida no encontrada o cancelada o enviada";
        }
    Cliente c=buscarCliente(cedula);
        if (c==null){
            return "Cliente no encontrado";
        }
        
        if (asientoClienteSalida(cedula, s)>=2) {
            return "EL CLIENTE YA COMPRO 2 ASIENTOS";
        }
                        Asiento a=s.getMyBus().getMyasientos(numeroAsiento-1);
                        if (a.getEstado().equalsIgnoreCase("OCUPADO")){
                            return "Asiento ocupado";
                        }
                        if (s.ventaAsiento()) {
                            a.setEstado("OCUPADO");
                            myTiquetes.add(new Tiquete(s,a,(this.myTiquetes.size()+1),c));
                            this.venta=this.venta+myTiquetes.getLast().getPrecio();
                            return "VENTA EXITOSA"+"\n"+myTiquetes.getLast().toString();
                        }
                        return "No hay asientos disponibles";
                    
    }
    
    public String venderTiqueteIdayVuelta(int idSalida1, String cedula,int numeroAsiento1){
        String cad1=venderTiquete(idSalida1, cedula, numeroAsiento1);
        if (cad1.contains("VENTA EXITOSA")) {
                Tiquete t1=myTiquetes.get(myTiquetes.size()-1);
                Float descuento=(t1.getPrecio()*2f)*0.1f;
                t1.setPrecio(t1.getPrecio()*0.9f);
                venta = venta-descuento;
                return "VENTA IDA Y VUELTA EXITOSA"+
                        "\n DESCUENTO APLICADO: $"+descuento+
                        "\n TOTAL: "+(t1.getPrecio()*2)+
                        "\n TIQUETE IDA: "+t1.toString()+
                        "\n TIQUETE VUELTA: "+" Ya cobrado se le asignara en el destino";
        }
        return "Error en tiquete ida: "+cad1;
    }
    
    private ArrayList<Tiquete> tiquetesDeSalida(Salida s1){
        ArrayList<Tiquete> cad=new  ArrayList<>();
        for (Tiquete t:myTiquetes){
            if (t.getSalida()==s1&&t.getEstado().equalsIgnoreCase(VIGENTE)) {
                cad.add(t);
            }
        }
        return cad;
    }
    
    private Salida buscarSalidaReprogramar(Tiquete t){
        for (Salida s1:mySalidas){
            if (s1.getFechaSalida().equals(t.getSalida().getFechaSalida())||s1.getFechaSalida().minusDays(1).equals(t.getSalida().getFechaSalida())){
                if (s1.getMyRuta()==t.getSalida().getMyRuta()&&s1.getEstado().equalsIgnoreCase(PROGRAMADA)&&s1.getAsientoLibre()!=Integer.MAX_VALUE){
                    return s1;
                }
            } 
        }
        return null;
    }
    
    public String cancelarSalida(int idSalida){
    Salida s=buscarSalida(idSalida);
        if (s!=null){
            String cadString="SALIDA CANCELADA CORRECTAMENTE "+s.toString();
                int reprogramados=0;
                int cancelados=0;
                s.cancelarSalida();
                    for (Tiquete t:tiquetesDeSalida(s)){
                        Salida salida=buscarSalidaReprogramar(t);
                        cadString=cadString+"\n"+t.reporte();
                        if (salida!=null){
                        int indice=salida.getAsientoLibre();
                        t.setAsiento(salida.getMyBus().getMyasientos(indice));
                        salida.getMyBus().getMyasientos(indice).setEstado("OCUPADO");
                        t.setSalida(salida);
                        salida.ventaAsiento();
                        reprogramados++;
                        cadString=cadString+"REPROGRAMADO: SILLA:"+t.getAsiento().getNumero();
                        }
                        else{
                        t.setEstado("REEMBOLSADO");
                        reembolso=reembolso+t.getPrecio();
                        cancelados++; 
                        cadString=cadString+"REEMBOLSADO: (sin cupo)";
                        }
                    }
                    cadString=cadString+"\nTIQUETES REPROGRAMADOS"+reprogramados+
                            "\nTIQUETES CANCELADOS"+cancelados;
                    return cadString;
        }
        return "Salida no encontrada o ya cancelada";
    }
    
    private Float totalVentasPorRuta(Ruta r) {
    Float total = 0f;
    for (Tiquete t : myTiquetes) {
        if (t.getSalida().getMyRuta() == r &&
            !t.getEstado().equalsIgnoreCase("REEMBOLSADO")) {
            total += t.getPrecio();
        }
    }
    return total;
    }

    private int cantTiquetesPorRuta(Ruta r) {
    int cant=0;
    for (Tiquete t : myTiquetes) {
        if (t.getSalida().getMyRuta()==r&&!t.getEstado().equalsIgnoreCase("REEMBOLSADO")){
            cant++;
        }
    }
    return cant;
    }

    public String reportePorRuta() {
    String cad = "=== VENTAS POR RUTA ===\n";
    for (Ruta r : myRutas) {
        cad += r.getCodigo() + " " + r.getorigen() + "-" + r.getdestino() +
               " | Tiquetes: " + cantTiquetesPorRuta(r) +
               " | Total: $" + totalVentasPorRuta(r) + "\n";
    }
    return cad;
    }
    
    public String reporteCaja() {
    Float ingresoNeto = venta - reembolso;
    return "REPORTE DIARIO - RUTAS COLOMBIA" +
           "\nTotal vendido:     $" + venta +
           "\nTotal reembolsado: $" + reembolso +
           "\nIngreso neto:      $" + ingresoNeto +
           "\nCaja final:        $" + (cajainicial + ingresoNeto) +
           "\n\n" + reportePorRuta();
    }
    
    public String reportePorFechas(LocalDate inicio, LocalDate fin) {
    String cad = "=== VENTAS DEL " + inicio + " AL " + fin + " ===\n";
    Float total = 0f;
    for (Tiquete t : myTiquetes) {
        LocalDate fecha = t.getSalida().getFechaSalida();
        if (!fecha.isBefore(inicio) && !fecha.isAfter(fin) &&
            !t.getEstado().equalsIgnoreCase("REEMBOLSADO")) {
            total += t.getPrecio();
            cad += t.toString() + "\n";
        }
    }
    cad += "\nTotal: $" + total;
    return cad;
    }
    
    public String actualizarSalidas(LocalDate DIA){
        for (Salida salida:mySalidas){
            salida.salidasAct(DIA);
        }
        return "ACTUALIZADO CORRECTAMENTE";
    }
    public ArrayList<String> cedulasClientes(){
        ArrayList<String> cad=new ArrayList<>();
        for (Cliente c:myClientes){
            cad.add(c.getcedula());
        }
        
        return cad;
    }
    
    private String tiquetesComprados(Cliente c){
        String cad=" ";
        for (Tiquete t:myTiquetes){
            if (t.getMyCliente()==c) {
                cad=cad+"\nTQ-"+t.getIdtiquete()+"|"+t.getSalida().getMyRuta().getorigen()+"--->"+
                        t.getSalida().getMyRuta().getdestino()+"|"+t.getSalida().getFechaSalida()+
                        " "+t.getSalida().getHorasalida()+" BUS: "+t.getSalida().getMyBus().getPlaca()+
                        " SILLA:"+t.getAsiento().getNumero()+"|"+t.getPrecio()+"\n"+t.getEstado();
                
            }
        }
        return cad;
    }
    
    private int numeroTiquetesComprados(Cliente c){
        int totaltiquetes=0;
        for (Tiquete t:myTiquetes){
            if (t.getMyCliente()==c) {
            totaltiquetes++;    
            }
        }
        return totaltiquetes;
    }
    
        private int numeroTiquetesReembolsados(Cliente c){
        int totaltiquetes=0;
        for (Tiquete t:myTiquetes){
            if (t.getMyCliente()==c&&t.getEstado().equalsIgnoreCase("REEMBOLSADO")) {
            totaltiquetes++;    
            }
        }
        return totaltiquetes;
        }
        
    private String Totales(Cliente c){
    String cad=" ";
    Float total=0f;
    Float reembolso=0f;
        for (Tiquete t:myTiquetes){
            if (t.getMyCliente()==c) {
            total=total+t.getPrecio();
                if (t.getEstado().equalsIgnoreCase("REEMBOLSADO")) {
                reembolso=reembolso+t.getPrecio();
                }
            }
        }
        cad="TOTAL PAGADO: "+total+"\n TOTAL REEMBOLSADO: "+reembolso;
        
        return cad;
    }
            
    public String buscarPasajero(String cedula){
        if (cedula==null) {
            return "Crear clientes";
        }
    Cliente c=buscarCliente(cedula);
    String cad=" HISTORIAL DEL PASAJERO"+"\n Cedula: "+c.getcedula()+"\n Nombre: "+c.getnombre()+"\n Correo: "+c.getCorreo();
    cad=cad+"\n TIQUETES COMPRADOS "+"\n"+tiquetesComprados(c);
    cad=cad+"\nTOTAL TIQUETES COMPRADOS:"+numeroTiquetesComprados(c);
    cad=cad+"\nTOTAL TIQUETES REEMBOLSADOS:"+numeroTiquetesReembolsados(c);

    cad=cad+"\n"+Totales(c);
    String USU="NO FRECUENTE";
        if (numeroTiquetesComprados(c)>=5) {
        USU="FRECUENTE";
        }
    cad=cad+"\nClasificacion calculada: "+USU;
    return cad;
    }
    
    public String sillasDisponibles(int Idsalida){
    String cad="______SILLAS DISPONIBLES______";
    Salida s=buscarSalida(Idsalida);
        if (s==null) {
           return "SALIDA NO ENCONTRADA";
        }
        for (int i=0;i>s.getMyBus().getCapacidad();i++){
            if (s.getMyBus().getMyasientos(i).getEstado().equalsIgnoreCase("DISPONIBLE")) {
                cad=cad+"\n SILLA"+(i+1)+" DISPONIBLE";
            }
        }
        return cad;
    }
}