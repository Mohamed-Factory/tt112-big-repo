using System.Collections.Generic;

public class CsCart
{
    private readonly List<string> items = new List<string>();

    public void CsAddItem(string item)
    {
        items.Add(item);
    }

    public bool CsRemoveItem(string item)
    {
        return items.Remove(item);
    }
}
