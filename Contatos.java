import java.util.HashMap;

/**
 * Escreva uma descrição da classe Contatos aqui.
 * 
 * @author (seu nome) 
 * @version (um número da versão ou uma data)
 */
public class Contatos
{
    // variáveis de instância - substitua o exemplo abaixo pelo seu próprio
    private HashMap<String, String> contatos;

    /**
     * Construtor para objetos da classe Contatos
     */
    public Contatos()
    {
        // inicializa variáveis de instância
        contatos = new HashMap<>();
    }

    public void cadastrarNumero(String nome, String numero)
    {
        contatos.put(nome, numero);
    }
    
    public String buscarNumero(String nome)
    {   
        return contatos.get(nome);
    }
}