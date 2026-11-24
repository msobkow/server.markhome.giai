// Description: Java 25 implementation of a GelCounter history buffer object

/*
 *	server.markhome.giai.GiKb
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation 1.1 Fractal GiKb
 *	
 *	Copyright 2016-2027 Mark Stephen Sobkow
 *	
 *	This file is part of the Guided Intelligence Architecture Implementation 1.1 Fractal GiKb.
 *	
 *	Guided Intelligence Architecture Implementation Fractal GiKb is available under dual commercial
 *	license from Mark Stephen Sobkow, or under the terms of the GNU General Public License, Version 3
 *	or later with classpath exception.
 *	
 *	Yorkton Code Fractal GiKb is free software: you can redistribute it and/or
 *	modify it under the terms of the GNU General Public License as published by the Free
 *	Software Foundation, either version 3 of the License, or (at your option) any later version.
 *	
 *	Guided Intelligence Architecture Implementation Fractal GiKb is distributed in the hope that it will be useful,
 *	but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A
 *	PARTICULAR PURPOSE express or implied unless required by Canadian Software Standards or
 *	International Law and Treaties.
 *	
 *	You should have received a copy of the GNU General Public License along with
 *	Guided Intelligence Architecture Implementation Fractal GiKb.  If not, see https://www.gnu.org/licenses/.
 *	
 *	If you wish to modify and use this code without publishing your changes,
 *	or integrate it with proprietary code, please contact Mark Stephen Sobkow
 *	for a commercial license at mark.sobkow@gmail.com
 */

package server.markhome.giai.v1_1.gikb.gikb.buff;

import java.lang.reflect.*;
import java.io.*;
import java.math.*;
import java.net.*;
import java.rmi.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.cf.CFXmlUtil;
import server.markhome.giai.v1_1.gikb.gikbpub.*;
import server.markhome.giai.v1_1.gikb.gikbpubobj.*;
import server.markhome.giai.v1_1.gikb.gikbprot.*;
import server.markhome.giai.v1_1.gikb.gikbprotobj.*;
import server.markhome.giai.v1_1.gikb.gikb.*;
import server.markhome.giai.v1_1.gikb.gikbobj.*;

public class GiKbBuffGelCounterH extends GiKbBuffGelInstructionH
    implements IGiKbGelCounterH
{
	protected String requiredCounterName;

    public GiKbBuffGelCounterH() {
            super();
		requiredCounterName = IGiKbPubGelCounter.COUNTERNAME_INIT_VALUE;
    }

    @Override
    public int getClassCode() {
            return( IGiKbGelCounter.CLASS_CODE );
    }

	@Override
	public String getRequiredCounterName() {
		return(requiredCounterName);
	}

	public void setRequiredCounterName( String value ) {
		if( value == null ) {
			throw new CFNullArgumentException( getClass(),
				"setRequiredCounterName",
				1,
				"value" );
		}
		else if( value.length() > 127 ) {
			throw new CFArgumentOverflowException( getClass(),
				"setRequiredCounterName",
				1,
				"value.length()",
				value.length(),
				127 );
		}
		requiredCounterName = value;
	}

    @Override
    public boolean equals( Object obj ) {
        if (obj == null) {
            return( false );
        }
        else if (obj instanceof IGiKbGelCounter) {
            IGiKbGelCounter rhs = (IGiKbGelCounter)obj;
        if (!super.equals(obj)) {
            return( false );
        }
			if( getRequiredCounterName() != null ) {
				if( rhs.getRequiredCounterName() != null ) {
					if( ! getRequiredCounterName().equals( rhs.getRequiredCounterName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredCounterName() != null ) {
					return( false );
				}
			}
            return( true );
        }
        else if (obj instanceof IGiKbGelCounterH) {
			if (!super.equals(obj)) {
				return( false );
			}
            IGiKbGelCounterH rhs = (IGiKbGelCounterH)obj;
        if (!super.equals(obj)) {
            return( false );
        }
			if( getRequiredCounterName() != null ) {
				if( rhs.getRequiredCounterName() != null ) {
					if( ! getRequiredCounterName().equals( rhs.getRequiredCounterName() ) ) {
						return( false );
					}
				}
				else {
					return( false );
				}
			}
			else {
				if( rhs.getRequiredCounterName() != null ) {
					return( false );
				}
			}
            return( true );
        }
        else if (obj instanceof IGiKbGelInstructionHPKey) {
			return( super.equals(obj) );
        }
        else {
			return( super.equals(obj) );
        }
    }
    
    @Override
    public int hashCode() {
        int hashCode = super.hashCode();
		if( getRequiredCounterName() != null ) {
			hashCode = hashCode + getRequiredCounterName().hashCode();
		}
        return( hashCode & 0x7fffffff );
    }

    @Override
    public int compareTo( Object obj ) {
        int cmp;
        if (obj == null) {
            return( 1 );
        }
        else if (obj instanceof IGiKbGelCounter) {
        cmp = super.compareTo(obj);
        if (cmp != 0) {
            return( cmp );
        }
        IGiKbGelCounter rhs = (IGiKbGelCounter)obj;
			if (getRequiredCounterName() != null) {
				if (rhs.getRequiredCounterName() != null) {
					cmp = getRequiredCounterName().compareTo( rhs.getRequiredCounterName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredCounterName() != null) {
				return( -1 );
			}
            return( 0 );
        }
        else if (obj instanceof IGiKbGelInstructionHPKey) {
        return( super.compareTo(obj) );
        }
        else if (obj instanceof IGiKbGelCounterH) {
        cmp = super.compareTo(obj);
        if (cmp != 0) {
            return( cmp );
        }
        IGiKbGelCounterH rhs = (IGiKbGelCounterH)obj;
			if (getRequiredCounterName() != null) {
				if (rhs.getRequiredCounterName() != null) {
					cmp = getRequiredCounterName().compareTo( rhs.getRequiredCounterName() );
					if( cmp != 0 ) {
						return( cmp );
					}
				}
				else {
					return( 1 );
				}
			}
			else if (rhs.getRequiredCounterName() != null) {
				return( -1 );
			}
            return( 0 );
        }
        else {
        return( super.compareTo(obj) );
        }
    }
	@Override
    public void set( IGiKbGelInstruction src ) {
		if( src instanceof GiKbBuffGelCounter ) {
			setGelCounter( (GiKbBuffGelCounter)src );
		}
		else {
			throw new CFUnsupportedClassException( getClass(),
				"compareTo",
				"src",
				src,
				"GiKbBuffGelCounter" );
		}
    }

	@Override
    public void setGelCounter( IGiKbGelCounter src ) {
        super.setGelInstruction( src );
		setRequiredCounterName( src.getRequiredCounterName() );
    }

	@Override
    public void set( IGiKbGelInstructionH src ) {
		if( src instanceof IGiKbGelCounterH ) {
			setGelCounter( (IGiKbGelCounterH)src );
		}
		else {
			throw new CFUnsupportedClassException( getClass(),
					"set",
					"src",
					src,
					"IGiKbGelCounterH" );
		}
    }

	@Override
    public void setGelCounter( IGiKbGelCounterH src ) {
        super.setGelInstruction( src );
		setRequiredCounterName( src.getRequiredCounterName() );
    }

    public String getXmlAttrFragment() {
        String ret = super.getXmlAttrFragment() 
			+ " RequiredCounterName=" + "\"" + StringEscapeUtils.escapeXml11( getRequiredCounterName() ) + "\"";
        return( ret );
    }

    public String toString() {
        String ret = "<GiKbBuffGelCounterH" + getXmlAttrFragment() + "/>";
        return( ret );
    }
}
