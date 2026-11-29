// Description: Java 25 JPA implementation of BlobDef history objects

/*
 *	server.markhome.giai.BusModel
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model
 *	
 *	Copyright 2016-2027 Mark Stephen Sobkow
 *	
 *	This file is part of the Yorkton Code Fractal Business Model.
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model
 *	is available under dual commercial license from Mark Stephen Sobkow, or under the terms
 *	of the GNU General Public License, Version 3 or later with classpath exception.
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model is
 *	free software: you can redistribute it and/or modify it under the terms of the GNU General
 *	Public License as published by the Free Software Foundation, either version 3 of the License, or
 *	(at your option) any later version.
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model is
 *	distributed in the hope that it will be useful, but WITHOUT ANY WARRANTY; without even
 *	the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE express or
 *	implied unless required by Canadian Software Standards or International Law and Treaties.
 *	
 *	You should have received a copy of the GNU General Public License along with
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model.
 *	If not, see https://www.gnu.org/licenses/.
 *	
 *	If you wish to modify and use this code without publishing your changes, or integrate
 *	it with proprietary code, please contact Mark Stephen Sobkow for a commercial license
 *	at mark.sobkow@gmail.com
 *	
 */

package server.markhome.giai.v1_1.busmodel.busmodel.jpa;

import java.io.Serializable;
import java.math.*;
import java.time.*;
import java.util.*;
import jakarta.persistence.*;
import jakarta.transaction.Transactional;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.cf.CFXmlUtil;
import server.markhome.giai.v1_1.secure.secure.*;
import server.markhome.giai.v1_1.internet.internet.*;
import server.markhome.giai.v1_1.busmodel.busmodel.*;
import server.markhome.giai.v1_1.secure.secure.jpa.*;
import server.markhome.giai.v1_1.internet.internet.jpa.*;

/**
 *  BusModelJpaBlobDefH provides history objects matching the BusModelBlobDef change history.
 *	Note that because all indexes are historical with multiple instances of history records, the only key that can be unique is the primary key of a history table.
 */
@Entity
@Table(
    name = "blbdef_h", schema = "BusModel11",
    indexes = {
        @Index(name = "BlobDefIdIdx_h", columnList = "auditClusterId, auditStamp, auditAction, requiredRevision, auditSessionId, Id", unique = true)
    }
)
@Inheritance(strategy = InheritanceType.JOINED)
@DiscriminatorValue("43023")
@Transactional(Transactional.TxType.REQUIRED)
@PersistenceContext(unitName = "BusModelPU")
public class BusModelJpaBlobDefH extends BusModelJpaAtomH
    implements IBusModelBlobDefH
{
	@Column( name="db_max_len", nullable=false )
	protected int requiredMaxLen;
	@Column( name="InitVal", nullable=true, length=16384 )
	protected byte[] optionalInitValue;

    public BusModelJpaBlobDefH() {
            super();
		requiredMaxLen = IBusModelPubBlobDef.MAXLEN_INIT_VALUE;
		optionalInitValue = null;
    }

    @Override
    public int getClassCode() {
            return( IBusModelBlobDef.CLASS_CODE );
    }

	@Override
	public int getRequiredMaxLen() {
		return(requiredMaxLen);
	}

	@Override
	public void setRequiredMaxLen( int value ) {
		if( value < IBusModelPubBlobDef.MAXLEN_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setRequiredMaxLen",
				1,
				"value",
				value,
				IBusModelPubBlobDef.MAXLEN_MIN_VALUE );
		}
		if( value > IBusModelPubBlobDef.MAXLEN_MAX_VALUE ) {
			throw new CFArgumentOverflowException( getClass(),
				"setRequiredMaxLen",
				1,
				"value",
				value,
				IBusModelPubBlobDef.MAXLEN_MAX_VALUE );
		}
		requiredMaxLen = value;
	}

	@Override
	public byte[] getOptionalInitValue() {
		return(optionalInitValue);
	}

	public void setOptionalInitValue( byte[] value ) {
		if( value != null && value.length > 16384 ) {
			throw new CFArgumentOverflowException( getClass(),
				"setOptionalInitValue",
				1,
				"value.length",
				value.length,
				16384 );
		}
		optionalInitValue = value;
	}

    @Override
    public boolean equals( Object obj ) {
        if (obj == null) {
            return( false );
        }
        else if (obj instanceof IBusModelBlobDef) {
            IBusModelBlobDef rhs = (IBusModelBlobDef)obj;
        if (!super.equals(obj)) {
            return( false );
        }
			if( getRequiredMaxLen() != rhs.getRequiredMaxLen() ) {
				return( false );
			}
			if( getOptionalInitValue() != null ) {
				if( rhs.getOptionalInitValue() != null ) {
					if( ! getOptionalInitValue().equals( rhs.getOptionalInitValue() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalInitValue() != null ) {
					return( false );
				}
			}
            return( true );
        }
        else if (obj instanceof IBusModelBlobDefH) {
			if (!super.equals(obj)) {
				return( false );
			}
            IBusModelBlobDefH rhs = (IBusModelBlobDefH)obj;
        if (!super.equals(obj)) {
            return( false );
        }
			if( getRequiredMaxLen() != rhs.getRequiredMaxLen() ) {
				return( false );
			}
			if( getOptionalInitValue() != null ) {
				if( rhs.getOptionalInitValue() != null ) {
					if( ! getOptionalInitValue().equals( rhs.getOptionalInitValue() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getOptionalInitValue() != null ) {
					return( false );
				}
			}
            return( true );
        }
        else if (obj instanceof IBusModelValueHPKey) {
			return( super.equals(obj) );
        }
        else {
			return( super.equals(obj) );
        }
    }
    
    @Override
    public int hashCode() {
        int hashCode = super.hashCode();
		hashCode = hashCode + getRequiredMaxLen();
		if( getOptionalInitValue() != null ) {
			hashCode = hashCode + getOptionalInitValue().hashCode();
		}
        return( hashCode & 0x7fffffff );
    }

    @Override
    public int compareTo( Object obj ) {
        int cmp;
        if (obj == null) {
            return( 1 );
        }
        else if (obj instanceof IBusModelBlobDef) {
        cmp = super.compareTo(obj);
        if (cmp != 0) {
            return( cmp );
        }
        IBusModelBlobDef rhs = (IBusModelBlobDef)obj;
			if( getRequiredMaxLen() < rhs.getRequiredMaxLen() ) {
				return( -1 );
			}
			else if( getRequiredMaxLen() > rhs.getRequiredMaxLen() ) {
				return( 1 );
			}
			if( getOptionalInitValue() != null ) {
				if( rhs.getOptionalInitValue() != null ) {
					byte[] larr = getOptionalInitValue();
					byte[] rarr = rhs.getOptionalInitValue();
					int llen = larr.length;
					int rlen = rarr.length;
					int idx = 0;
					byte lval;
					byte rval;
					while( ( idx < llen ) && ( idx < rlen ) ) {
						lval = larr[idx];
						rval = rarr[idx];
						if( lval < rval ) {
							return( -1 );
						}
						else if( lval > rval ) {
							return( 1 );
						}
						idx ++;
					}
					if( llen < rlen ) {
						return( -1 );
					}
					else if( llen > rlen ) {
						return( 1 );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalInitValue() != null ) {
					return( -1 );
				}
			}
            return( 0 );
        }
        else if (obj instanceof IBusModelValueHPKey) {
        return( super.compareTo(obj) );
        }
        else if (obj instanceof IBusModelBlobDefH) {
        cmp = super.compareTo(obj);
        if (cmp != 0) {
            return( cmp );
        }
        IBusModelBlobDefH rhs = (IBusModelBlobDefH)obj;
			if( getRequiredMaxLen() < rhs.getRequiredMaxLen() ) {
				return( -1 );
			}
			else if( getRequiredMaxLen() > rhs.getRequiredMaxLen() ) {
				return( 1 );
			}
			if( getOptionalInitValue() != null ) {
				if( rhs.getOptionalInitValue() != null ) {
					byte[] larr = getOptionalInitValue();
					byte[] rarr = rhs.getOptionalInitValue();
					int llen = larr.length;
					int rlen = rarr.length;
					int idx = 0;
					byte lval;
					byte rval;
					while( ( idx < llen ) && ( idx < rlen ) ) {
						lval = larr[idx];
						rval = rarr[idx];
						if( lval < rval ) {
							return( -1 );
						}
						else if( lval > rval ) {
							return( 1 );
						}
						idx ++;
					}
					if( llen < rlen ) {
						return( -1 );
					}
					else if( llen > rlen ) {
						return( 1 );
					}
				}
				else {
					return( 1 );
				}
			}
			else {
				if( rhs.getOptionalInitValue() != null ) {
					return( -1 );
				}
			}
            return( 0 );
        }
        else {
        return( super.compareTo(obj) );
        }
    }
	@Override
    public void set( IBusModelValue src ) {
		if( src instanceof IBusModelBlobDef ) {
			setBlobDef( (IBusModelBlobDef)src );
		}
		else {
			throw new CFUnsupportedClassException( getClass(),
				"compareTo",
				"src",
				src,
				"BusModelJpaBlobDef" );
		}
    }

	@Override
    public void setBlobDef( IBusModelBlobDef src ) {
        super.setAtom( src );
		setRequiredMaxLen( src.getRequiredMaxLen() );
		setOptionalInitValue( src.getOptionalInitValue() );
    }

	@Override
    public void set( IBusModelValueH src ) {
		if( src instanceof IBusModelBlobDefH ) {
			setBlobDef( (IBusModelBlobDefH)src );
		}
		else {
			throw new CFUnsupportedClassException( getClass(),
					"set",
					"src",
					src,
					"IBusModelBlobDefH" );
		}
    }

	@Override
    public void setBlobDef( IBusModelBlobDefH src ) {
        super.setAtom( src );
		setRequiredMaxLen( src.getRequiredMaxLen() );
		setOptionalInitValue( src.getOptionalInitValue() );
    }

    public String getXmlAttrFragment() {
        String ret = super.getXmlAttrFragment() 
			+ " RequiredMaxLen=" + "\"" + Integer.toString( getRequiredMaxLen() ) + "\""
			+ " OptionalInitValue=" + ( ( getOptionalInitValue() == null ) ? "null" : "\"" + Base64.encodCFCore64( getOptionalInitValue() ) + "\"" );
        return( ret );
    }

    public String toString() {
        String ret = "<BusModelJpaBlobDefH" + getXmlAttrFragment() + "/>";
        return( ret );
    }
}
