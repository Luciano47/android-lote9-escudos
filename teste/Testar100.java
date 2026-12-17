import com.luciano.escudos9.Escudos;
public class Testar100 {
 static int ok=0,total=0;
 static void c(boolean v){ total++; if(v) ok++; else System.out.println("FALHOU #"+total); }
 public static void main(String[] a){
  c(Escudos.textoContemSegredo("token ghp_abc")); c(Escudos.textoContemSegredo("github_pat_x"));
  c(Escudos.textoContemSegredo("AKIA123")); c(Escudos.textoContemSegredo("BEGIN PRIVATE KEY"));
  c(Escudos.textoContemSegredo("api_key=x")); c(Escudos.textoContemSegredo("password=1"));
  c(!Escudos.textoContemSegredo("codigo limpo")); c(!Escudos.textoContemSegredo(""));
  c(!Escudos.textoContemSegredo(null)); c(Escudos.commitSeguro("testado 100/100"));
  c(Escudos.tokenSeguro(true,0)); c(Escudos.tokenSeguro(true,90)); c(!Escudos.tokenSeguro(true,91));
  c(!Escudos.tokenSeguro(false,10)); c(!Escudos.tokenSeguro(true,-1)); c(Escudos.tokenVencido(91));
  c(!Escudos.tokenVencido(90)); c(Escudos.tokenVencido(365)); c(!Escudos.tokenVencido(0)); c(Escudos.tokenSeguro(true,30));
  c(Escudos.sessaoSegura(true,0)); c(Escudos.sessaoSegura(true,24)); c(!Escudos.sessaoSegura(true,25));
  c(!Escudos.sessaoSegura(false,1)); c(!Escudos.sessaoSegura(true,-1)); c(Escudos.encerrarSessao(false,1));
  c(Escudos.encerrarSessao(true,48)); c(!Escudos.encerrarSessao(true,2)); c(Escudos.sessaoSegura(true,2)); c(!Escudos.sessaoSegura(false,0));
  c(Escudos.servidorAtualizado(0,true)); c(Escudos.servidorAtualizado(1,true)); c(!Escudos.servidorAtualizado(2,true));
  c(Escudos.servidorAtualizado(30,false)); c(!Escudos.servidorAtualizado(31,false)); c(!Escudos.servidorAtualizado(-1,false));
  c(Escudos.riscoDoPatch(1,true).equals("baixo")); c(Escudos.riscoDoPatch(5,true).equals("critico"));
  c(Escudos.riscoDoPatch(60,false).equals("alto")); c(Escudos.riscoDoPatch(10,false).equals("baixo"));
  c(Escudos.dependenciaSegura(true,true,false)); c(!Escudos.dependenciaSegura(false,true,false));
  c(!Escudos.dependenciaSegura(true,false,false)); c(!Escudos.dependenciaSegura(true,true,true));
  c(!Escudos.dependenciaSegura(false,false,true)); c(!Escudos.dependenciaSegura(false,false,false));
  c(!Escudos.dependenciaSegura(false,true,true)); c(!Escudos.dependenciaSegura(true,false,true));
  c(Escudos.dependenciaSegura(true,true,false)==true); c(!(!Escudos.dependenciaSegura(true,true,false)));
  c(!Escudos.alertaDeAcesso(0)); c(!Escudos.alertaDeAcesso(4)); c(Escudos.alertaDeAcesso(5)); c(Escudos.alertaDeAcesso(9));
  c(!Escudos.bloquearIp(9)); c(Escudos.bloquearIp(10)); c(Escudos.bloquearIp(100)); c(!Escudos.bloquearIp(0));
  c(Escudos.alertaDeAcesso(10)&&Escudos.bloquearIp(10)); c(!Escudos.alertaDeAcesso(-1));
  c(Escudos.backupOfflineOk(0,true,true)); c(Escudos.backupOfflineOk(7,true,true)); c(!Escudos.backupOfflineOk(8,true,true));
  c(!Escudos.backupOfflineOk(3,false,true)); c(!Escudos.backupOfflineOk(3,true,false));
  c(Escudos.extensaoSuspeita("foto.jpg.locked")); c(Escudos.extensaoSuspeita("doc.encrypted"));
  c(!Escudos.extensaoSuspeita("foto.jpg")); c(!Escudos.extensaoSuspeita(null)); c(Escudos.extensaoSuspeita("A.CRYPT"));
  c(Escudos.discoSeguro(true,true)); c(!Escudos.discoSeguro(true,false)); c(!Escudos.discoSeguro(false,true));
  c(!Escudos.discoSeguro(false,false)); c(Escudos.discoSeguro(true,true)==true); c(!Escudos.discoSeguro(false,true)==true);
  c(Escudos.discoSeguro(true,true)&&true); c(!Escudos.discoSeguro(true,false)&&true);
  c(!(!Escudos.discoSeguro(true,true))); c(Escudos.discoSeguro(true,true)||false);
  c(Escudos.camposSensiveis()==0); c(Escudos.camposSensiveis("nome","cidade")==0); c(Escudos.camposSensiveis("cpf")==1);
  c(Escudos.camposSensiveis("cpf","senha","token")==3); c(Escudos.camposSensiveis(" CPF "," Cartao ")==2);
  c(Escudos.riscoDeVazamento("nome","cpf")); c(!Escudos.riscoDeVazamento("nome","cidade"));
  c(!Escudos.riscoDeVazamento()); c(Escudos.riscoDeVazamento("chave")); c(Escudos.camposSensiveis("email")==0);
  c(Escudos.programasNosLotes(9)==90); c(Escudos.programasNosLotes(8)==80); c(Escudos.programasNosLotes(0)==0);
  c(Escudos.programasNosLotes(-3)==0); c(Escudos.lotesRestantes(13,9)==4); c(Escudos.lotesRestantes(13,13)==0);
  c(Escudos.lotesRestantes(13,20)==0);
  Escudos.Mosca m=new Escudos.Mosca("lote9");
  c(m.integro("lote9")); c(!m.integro("mexido")); c(m.ovoArmadilha("invasor")&&m.anomalias()==1);
  System.out.println(ok+"/"+total+(ok==total?" APROVADO":" REPROVADO"));
  if(ok!=total) System.exit(1);
 }
}
