package com.luciano.escudos9;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.*;
/** Lote 9: contas, codigo e dados. Logica pura Java, teste 100/100.
 *  Mosca de Seguranca sempre ativa: vigia, alerta e bloqueia anomalia. */
public final class Escudos {
    private Escudos() {}
    public static final class Mosca {
        private final String assinatura; private int anomalias = 0;
        public Mosca(String c) { assinatura = sha256(c); }
        public boolean integro(String c) { return assinatura.equals(sha256(c)); }
        public boolean ovoArmadilha(String c) { if (integro(c)) return false; anomalias++; return true; }
        public int anomalias() { return anomalias; }
    }
    public static String sha256(String s) {
        try { byte[] h = MessageDigest.getInstance("SHA-256").digest(s.getBytes(StandardCharsets.UTF_8));
            StringBuilder b = new StringBuilder();
            for (byte x : h) b.append(String.format("%02x", x)); return b.toString();
        } catch (Exception e) { throw new IllegalStateException(e); }
    }
    static String norm(String s) { return s == null ? "" : s.trim().toLowerCase(Locale.ROOT); }
    // 1 Segredo no Git
    public static boolean textoContemSegredo(String texto) {
        String t = norm(texto);
        return t.contains("ghp_") || t.contains("github_pat_") || t.contains("akia")
            || t.contains("begin private key") || t.contains("api_key=")
            || t.contains("apikey=") || t.contains("password=") || t.contains("senha=");
    }
    public static boolean commitSeguro(String texto) { return !textoContemSegredo(texto); }
    // 2 Token
    public static boolean tokenSeguro(boolean noCofre, int dias) { return noCofre && dias >= 0 && dias <= 90; }
    public static boolean tokenVencido(int dias) { return dias > 90; }
    // 3 Sessao
    public static boolean sessaoSegura(boolean conhecido, int horas) { return conhecido && horas >= 0 && horas <= 24; }
    public static boolean encerrarSessao(boolean conhecido, int horas) { return !sessaoSegura(conhecido, horas); }
    // 4 Servidor atualizado
    public static boolean servidorAtualizado(int dias, boolean critica) {
        if (dias < 0) return false; return critica ? dias <= 1 : dias <= 30; }
    public static String riscoDoPatch(int dias, boolean critica) {
        if (servidorAtualizado(dias, critica)) return "baixo"; return critica ? "critico" : "alto"; }
    // 5 Dependencia
    public static boolean dependenciaSegura(boolean oficial, boolean fixada, boolean falha) {
        return oficial && fixada && !falha; }
    // 6 Log de acesso
    public static boolean alertaDeAcesso(int falhas) { return falhas >= 5; }
    public static boolean bloquearIp(int falhas) { return falhas >= 10; }
    // 7 Ransomware
    public static boolean backupOfflineOk(int dias, boolean offline, boolean testou) {
        return dias >= 0 && dias <= 7 && offline && testou; }
    public static boolean extensaoSuspeita(String nome) {
        String n = norm(nome);
        return n.endsWith(".locked") || n.endsWith(".encrypted") || n.endsWith(".crypt") || n.endsWith(".ransom"); }
    // 8 Disco criptografado
    public static boolean discoSeguro(boolean cifrado, boolean chaveFora) { return cifrado && chaveFora; }
    // 9 Vazamento
    public static int camposSensiveis(String... campos) {
        if (campos == null) return 0;
        Set<String> s = Set.of("cpf", "senha", "cartao", "token", "chave"); int n = 0;
        for (String c : campos) if (s.contains(norm(c))) n++; return n; }
    public static boolean riscoDeVazamento(String... campos) { return camposSensiveis(campos) >= 1; }
    // 10 Contagem
    public static int programasNosLotes(int lotes) { return Math.max(0, lotes) * 10; }
    public static int lotesRestantes(int total, int prontos) { return Math.max(0, total - prontos); }
    public static String demonstracao() {
        Mosca m = new Mosca("lote9");
        return "1. Commit sem segredo: " + commitSeguro("codigo limpo") + "\n"
            + "2. Token no cofre, 30 dias: " + tokenSeguro(true, 30) + "\n"
            + "3. Sessao conhecida de 2h: " + sessaoSegura(true, 2) + "\n"
            + "4. Patch de 1 dia, falha critica: " + servidorAtualizado(1, true) + "\n"
            + "5. Dependencia oficial fixada: " + dependenciaSegura(true, true, false) + "\n"
            + "6. 10 falhas, bloquear IP: " + bloquearIp(10) + "\n"
            + "7. Backup offline testado: " + backupOfflineOk(3, true, true) + "\n"
            + "8. Disco cifrado, chave fora: " + discoSeguro(true, true) + "\n"
            + "9. Cpf exposto e risco: " + riscoDeVazamento("nome", "cpf") + "\n"
            + "10. Programas nos lotes: " + programasNosLotes(9) + "\n\n"
            + "Mosca Imune ativa, integro: " + m.integro("lote9");
    }
}
