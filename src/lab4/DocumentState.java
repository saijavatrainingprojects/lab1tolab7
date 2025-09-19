package lab4;
//Enumeration definition
public enum DocumentState {
 //Values with abstract method
	DRAFT {
        @Override
        public DocumentState next() {
            return REVIEW;
        }
    },
    REVIEW {
        @Override
        public DocumentState next() {
            return APPROVED;
        }
    },
    APPROVED {
        @Override
        public DocumentState next() {
            return PUBLISHED;
        }
    },
    PUBLISHED {
        @Override
        public DocumentState next() {
            return ARCHIVED;
        }
    },
    ARCHIVED {
        @Override
        public DocumentState next() {
            throw new IllegalStateException("Archived is the final state. No further transitions allowed.");
        }
    };

    public abstract DocumentState next();
}
