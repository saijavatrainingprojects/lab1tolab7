package lab4;

public class Document {	
		String documentState;
		DocumentState currentState;
		 Document() {
            this.currentState = DocumentState.DRAFT;
        }

        public DocumentState getState() {
            return this.currentState;
        }

        public String getdocumentState() {
            return this.documentState;
        }
		
       
	public void transitionTo(DocumentState nextState)
	{
		
		if(currentState.next()==nextState)
		{
			System.out.println("Valid");
			this.currentState=nextState;
			
		}
		else
		{
			System.out.println("Invalid");
		}
	}
	
	 public static void main(String[] args) {
		 Document doc = new Document();
		 doc.transitionTo(DocumentState.REVIEW); // Valid → success
		 doc.transitionTo(DocumentState.PUBLISHED); // Invalid → error
		 doc.transitionTo(DocumentState.APPROVED); // Valid only if in REVIEW
		 
		}

}
