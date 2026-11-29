public class Persona{
    private String nome;
    private Tool[] tool;
    private int nTool;
    private int forza;

    public Persona(String nome, int maxDim, int forza) {
        this.nome = nome;
        this.tool = new Tool[maxDim];
        this.nTool = 0;
        this.forza = forza;
    }
    public Persona(String nome, int forza) {
        this.nome = nome;
        this.tool = new Tool[10];
        this.nTool = 0;
        this.forza = forza;
    }
    public void svolgiAzione(Azione azione) {
        this.forza += azione.getImpatto();
    }
    public String getNome() {
        return nome;
    }
    public int getForza() {
        return forza;
    }
    public void inserisciTool(Tool tool) {
        if(this.nTool < this.tool.length) {
            ampliaTool(tool);
        }
        this.tool[nTool] = tool;
        this.nTool++;
    }
    public Tool[] getTool() {
        return tool;
    }
    public Tool getToolAtIndex(int index) {
        return this.tool[index];
    }
    private void ampliaTool(Tool tool) {
        Tool[] temp = new Tool[this.tool.length*2];
        for(int i = 0; i < this.tool.length; i++) {
            temp[i] = this.tool[i];
        }
        this.tool = temp;
    }
}
