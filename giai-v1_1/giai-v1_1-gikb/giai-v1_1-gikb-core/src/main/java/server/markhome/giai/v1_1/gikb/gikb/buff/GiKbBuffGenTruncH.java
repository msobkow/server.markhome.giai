// Description: Java 25 implementation of a GenTrunc history buffer object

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

public class GiKbBuffGenTruncH extends GiKbBuffGenRuleH
    implements IGiKbGenTruncH
{
	protected int requiredTruncateAt;

    public GiKbBuffGenTruncH() {
            super();
		requiredTruncateAt = IGiKbPubGenTrunc.TRUNCATEAT_INIT_VALUE;
    }

    @Override
    public int getClassCode() {
            return( IGiKbGenTrunc.CLASS_CODE );
    }

	@Override
	public int getRequiredTruncateAt() {
		return(requiredTruncateAt);
	}

	@Override
	public void setRequiredTruncateAt( int value ) {
		if( value < IGiKbPubGenTrunc.TRUNCATEAT_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setRequiredTruncateAt",
				1,
				"value",
				value,
				IGiKbPubGenTrunc.TRUNCATEAT_MIN_VALUE );
		}
		if( value > IGiKbPubGenTrunc.TRUNCATEAT_MAX_VALUE ) {
			throw new CFArgumentOverflowException( getClass(),
				"setRequiredTruncateAt",
				1,
				"value",
				value,
				IGiKbPubGenTrunc.TRUNCATEAT_MAX_VALUE );
		}
		requiredTruncateAt = value;
	}

    @Override
    public boolean equals( Object obj ) {
        if (obj == null) {
            return( false );
        }
        else if (obj instanceof IGiKbGenTrunc) {
            IGiKbGenTrunc rhs = (IGiKbGenTrunc)obj;
        if (!super.equals(obj)) {
            return( false );
        }
			if( getRequiredTruncateAt() != rhs.getRequiredTruncateAt() ) {
				return( false );
			}
            return( true );
        }
        else if (obj instanceof IGiKbGenTruncH) {
			if (!super.equals(obj)) {
				return( false );
			}
            IGiKbGenTruncH rhs = (IGiKbGenTruncH)obj;
        if (!super.equals(obj)) {
            return( false );
        }
			if( getRequiredTruncateAt() != rhs.getRequiredTruncateAt() ) {
				return( false );
			}
            return( true );
        }
        else if (obj instanceof IGiKbGenItemHPKey) {
			return( super.equals(obj) );
        }
        else {
			return( super.equals(obj) );
        }
    }
    
    @Override
    public int hashCode() {
        int hashCode = super.hashCode();
		hashCode = hashCode + getRequiredTruncateAt();
        return( hashCode & 0x7fffffff );
    }

    @Override
    public int compareTo( Object obj ) {
        int cmp;
        if (obj == null) {
            return( 1 );
        }
        else if (obj instanceof IGiKbGenTrunc) {
        cmp = super.compareTo(obj);
        if (cmp != 0) {
            return( cmp );
        }
        IGiKbGenTrunc rhs = (IGiKbGenTrunc)obj;
			if( getRequiredTruncateAt() < rhs.getRequiredTruncateAt() ) {
				return( -1 );
			}
			else if( getRequiredTruncateAt() > rhs.getRequiredTruncateAt() ) {
				return( 1 );
			}
            return( 0 );
        }
        else if (obj instanceof IGiKbGenItemHPKey) {
        return( super.compareTo(obj) );
        }
        else if (obj instanceof IGiKbGenTruncH) {
        cmp = super.compareTo(obj);
        if (cmp != 0) {
            return( cmp );
        }
        IGiKbGenTruncH rhs = (IGiKbGenTruncH)obj;
			if( getRequiredTruncateAt() < rhs.getRequiredTruncateAt() ) {
				return( -1 );
			}
			else if( getRequiredTruncateAt() > rhs.getRequiredTruncateAt() ) {
				return( 1 );
			}
            return( 0 );
        }
        else {
        return( super.compareTo(obj) );
        }
    }
	@Override
    public void set( IGiKbGenItem src ) {
		if( src instanceof GiKbBuffGenTrunc ) {
			setGenTrunc( (GiKbBuffGenTrunc)src );
		}
		else {
			throw new CFUnsupportedClassException( getClass(),
				"compareTo",
				"src",
				src,
				"GiKbBuffGenTrunc" );
		}
    }

	@Override
    public void setGenTrunc( IGiKbGenTrunc src ) {
        super.setGenRule( src );
		setRequiredTruncateAt( src.getRequiredTruncateAt() );
    }

	@Override
    public void set( IGiKbGenItemH src ) {
		if( src instanceof IGiKbGenTruncH ) {
			setGenTrunc( (IGiKbGenTruncH)src );
		}
		else {
			throw new CFUnsupportedClassException( getClass(),
					"set",
					"src",
					src,
					"IGiKbGenTruncH" );
		}
    }

	@Override
    public void setGenTrunc( IGiKbGenTruncH src ) {
        super.setGenRule( src );
		setRequiredTruncateAt( src.getRequiredTruncateAt() );
    }

    public String getXmlAttrFragment() {
        String ret = super.getXmlAttrFragment() 
			+ " RequiredTruncateAt=" + "\"" + Integer.toString( getRequiredTruncateAt() ) + "\"";
        return( ret );
    }

    public String toString() {
        String ret = "<GiKbBuffGenTruncH" + getXmlAttrFragment() + "/>";
        return( ret );
    }
}
