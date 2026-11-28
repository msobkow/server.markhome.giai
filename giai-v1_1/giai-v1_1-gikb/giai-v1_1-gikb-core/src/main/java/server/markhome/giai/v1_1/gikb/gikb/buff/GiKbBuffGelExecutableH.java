// Description: Java 25 implementation of a GelExecutable history buffer object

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

public class GiKbBuffGelExecutableH extends GiKbBuffGelSequenceH
    implements IGiKbGelExecutableH
{
	protected long requiredGenItemId;

    public GiKbBuffGelExecutableH() {
            super();
		requiredGenItemId = IGiKbPubGelExecutable.GENITEMID_INIT_VALUE;
    }

    @Override
    public int getClassCode() {
            return( IGiKbGelExecutable.CLASS_CODE );
    }

	@Override
	public long getRequiredGenItemId() {
		return(requiredGenItemId);
	}

	@Override
	public void setRequiredGenItemId( long value ) {
		if( value < IGiKbPubGelExecutable.GENITEMID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setRequiredGenItemId",
				1,
				"value",
				value,
				IGiKbPubGelExecutable.GENITEMID_MIN_VALUE );
		}
		if( value > IGiKbPubGelExecutable.GENITEMID_MAX_VALUE ) {
			throw new CFArgumentOverflowException( getClass(),
				"setRequiredGenItemId",
				1,
				"value",
				value,
				IGiKbPubGelExecutable.GENITEMID_MAX_VALUE );
		}
		requiredGenItemId = value;
	}

    @Override
    public boolean equals( Object obj ) {
        if (obj == null) {
            return( false );
        }
        else if (obj instanceof IGiKbGelExecutable) {
            IGiKbGelExecutable rhs = (IGiKbGelExecutable)obj;
        if (!super.equals(obj)) {
            return( false );
        }
			if( getRequiredGenItemId() != rhs.getRequiredGenItemId() ) {
				return( false );
			}
            return( true );
        }
        else if (obj instanceof IGiKbGelExecutableH) {
			if (!super.equals(obj)) {
				return( false );
			}
            IGiKbGelExecutableH rhs = (IGiKbGelExecutableH)obj;
        if (!super.equals(obj)) {
            return( false );
        }
			if( getRequiredGenItemId() != rhs.getRequiredGenItemId() ) {
				return( false );
			}
            return( true );
        }
        else if (obj instanceof IGiKbGelInstructionHPKey) {
			return( super.equals(obj) );
        }
        else if (obj instanceof IGiKbGelExecutableByGenItemIdxKey) {
            IGiKbGelExecutableByGenItemIdxKey rhs = (IGiKbGelExecutableByGenItemIdxKey)obj;
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredGelCacheId() != rhs.getRequiredGelCacheId() ) {
				return( false );
			}
            return( true );
        }
        else {
			return( super.equals(obj) );
        }
    }
    
    @Override
    public int hashCode() {
        int hashCode = super.hashCode();
		hashCode = hashCode + (int)( getRequiredGenItemId() );
        return( hashCode & 0x7fffffff );
    }

    @Override
    public int compareTo( Object obj ) {
        int cmp;
        if (obj == null) {
            return( 1 );
        }
        else if (obj instanceof IGiKbGelExecutable) {
        cmp = super.compareTo(obj);
        if (cmp != 0) {
            return( cmp );
        }
        IGiKbGelExecutable rhs = (IGiKbGelExecutable)obj;
			if( getRequiredGenItemId() < rhs.getRequiredGenItemId() ) {
				return( -1 );
			}
			else if( getRequiredGenItemId() > rhs.getRequiredGenItemId() ) {
				return( 1 );
			}
            return( 0 );
        }
        else if (obj instanceof IGiKbGelInstructionHPKey) {
        return( super.compareTo(obj) );
        }
        else if (obj instanceof IGiKbGelExecutableH) {
        cmp = super.compareTo(obj);
        if (cmp != 0) {
            return( cmp );
        }
        IGiKbGelExecutableH rhs = (IGiKbGelExecutableH)obj;
			if( getRequiredGenItemId() < rhs.getRequiredGenItemId() ) {
				return( -1 );
			}
			else if( getRequiredGenItemId() > rhs.getRequiredGenItemId() ) {
				return( 1 );
			}
            return( 0 );
        }
        else if (obj instanceof IGiKbGelExecutableByGenItemIdxKey ) {
            IGiKbGelExecutableByGenItemIdxKey rhs = (IGiKbGelExecutableByGenItemIdxKey)obj;
			if( getRequiredTenantId() < rhs.getRequiredTenantId() ) {
				return( -1 );
			}
			else if( getRequiredTenantId() > rhs.getRequiredTenantId() ) {
				return( 1 );
			}
			if( getRequiredGelCacheId() < rhs.getRequiredGelCacheId() ) {
				return( -1 );
			}
			else if( getRequiredGelCacheId() > rhs.getRequiredGelCacheId() ) {
				return( 1 );
			}
            return( 0 );
        }
        else {
        return( super.compareTo(obj) );
        }
    }
	@Override
    public void set( IGiKbGelInstruction src ) {
		if( src instanceof GiKbBuffGelExecutable ) {
			setGelExecutable( (GiKbBuffGelExecutable)src );
		}
		else {
			throw new CFUnsupportedClassException( getClass(),
				"compareTo",
				"src",
				src,
				"GiKbBuffGelExecutable" );
		}
    }

	@Override
    public void setGelExecutable( IGiKbGelExecutable src ) {
        super.setGelSequence( src );
		setRequiredGenItemId( src.getRequiredGenItemId() );
    }

	@Override
    public void set( IGiKbGelInstructionH src ) {
		if( src instanceof IGiKbGelExecutableH ) {
			setGelExecutable( (IGiKbGelExecutableH)src );
		}
		else {
			throw new CFUnsupportedClassException( getClass(),
					"set",
					"src",
					src,
					"IGiKbGelExecutableH" );
		}
    }

	@Override
    public void setGelExecutable( IGiKbGelExecutableH src ) {
        super.setGelSequence( src );
		setRequiredGenItemId( src.getRequiredGenItemId() );
    }

    public String getXmlAttrFragment() {
        String ret = super.getXmlAttrFragment() 
			+ " RequiredGenItemId=" + "\"" + Long.toString( getRequiredGenItemId() ) + "\"";
        return( ret );
    }

    public String toString() {
        String ret = "<GiKbBuffGelExecutableH" + getXmlAttrFragment() + "/>";
        return( ret );
    }
}
