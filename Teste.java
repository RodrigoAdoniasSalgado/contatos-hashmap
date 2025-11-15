import java.util.HashMap;

/**
 * Escreva uma descrição da classe Contatos aqui.
 * 
 * @author (seu nome) 
 * @version (um número da versão ou uma data)
 */
public class Teste
{
    // variáveis de instância - substitua o exemplo abaixo pelo seu próprio
    private HashMap<String, String> contatos;

    /**
     * Construtor para objetos da classe Contatos
     */
    public Teste()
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
    
    public void tamanho()
    {
        System.out.println(contatos.size());
    }
    
    public void chaveExistente(String nome)
    {
        if(contatos.containsKey(nome))
        {
            System.out.println("A chave '" + nome + "' existe.");
        }
        else
        {
            System.out.println("A chave '" + nome + "'não existe.");
        }
    }
    
    public void imprimir()
    {
        for(String i : contatos.keySet())
        {
            System.out.println(i);
        }
    }
    
    
    //Ao adicionar uma entrada em um mapa com uma chave ja existente, ela mantem o nome e armazena o ultimo valor inserido.
    //Ao adicionar duas entradas em um mapa com mesmo valor, mas com chaves diferentes, cada chave se mantem e os valores se repetem.
    //Ao tentar procurar um valor e a chave fornecida não for existente, o metodo retorna "null".
}