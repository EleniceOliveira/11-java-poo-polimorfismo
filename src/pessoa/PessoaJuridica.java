package pessoa;

public class PessoaJuridica extends Pessoa {
  private String cnpj;

  public PessoaJuridica(String nome, String cnpj) {
    super(nome);
    this.cnpj = cnpj;
  }

  public String getCnpj() {
    return cnpj;
  }

  public void setCnpj(String cnpj) {
    this.cnpj = cnpj;
  }

  @Override
  public String getIdentificacao() {
    return "Pessoa Jurídica: " + getNome() + " | CNPJ: " + this.cnpj;
  }

  public String getIdentificacao(String telefone) {
    return "Pessoa Jurídica: " + getNome() + " | CNPJ: " + this.cnpj + " | Telefone: " + telefone;
  }
}
