// Description: Java 17 implJustProtementation of a GelCounter buffer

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

public class GiKbProtBuffGelCounter
	extends GiKbProtBuffGelInstruction
	implements IGiKbGelCounter
{
	protected String requiredCounterName;

	public GiKbProtBuffGelCounter() {
		super();
		requiredCounterName = IGiKbPubGelCounter.COUNTERNAME_INIT_VALUE;
	}

	@Override
	public int getClassCode() {
		return( IGiKbProtGelCounter.CLASS_CODE );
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
		if( obj == null ) {
			return( false );
		}
		else if( obj instanceof IGiKbProtGelCounter rhs ) {
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredGelCacheId() != rhs.getRequiredGelCacheId() ) {
				return( false );
			}
			if( getRequiredGelInstId() != rhs.getRequiredGelInstId() ) {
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
		else if( obj instanceof IGiKbProtGelCounterH rhs ) {
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredGelCacheId() != rhs.getRequiredGelCacheId() ) {
				return( false );
			}
			if( getRequiredGelInstId() != rhs.getRequiredGelInstId() ) {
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
		else if( obj instanceof IGiKbProtGelInstructionHPKey ) {
			IGiKbProtGelInstructionHPKey rhs = (IGiKbProtGelInstructionHPKey)obj;
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredGelCacheId() != rhs.getRequiredGelCacheId() ) {
				return( false );
			}
			if( getRequiredGelInstId() != rhs.getRequiredGelInstId() ) {
				return( false );
			}
			return( true );
		}
		else if( obj instanceof IGiKbPubGelCounter rhs ) {
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredGelCacheId() != rhs.getRequiredGelCacheId() ) {
				return( false );
			}
			if( getRequiredGelInstId() != rhs.getRequiredGelInstId() ) {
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
		else if( obj instanceof IGiKbPubGelCounterH rhs ) {
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredGelCacheId() != rhs.getRequiredGelCacheId() ) {
				return( false );
			}
			if( getRequiredGelInstId() != rhs.getRequiredGelInstId() ) {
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
		else if( obj instanceof IGiKbPubGelInstructionHPKey rhs ) {
			if( getRequiredTenantId() != rhs.getRequiredTenantId() ) {
				return( false );
			}
			if( getRequiredGelCacheId() != rhs.getRequiredGelCacheId() ) {
				return( false );
			}
			if( getRequiredGelInstId() != rhs.getRequiredGelInstId() ) {
				return( false );
			}
			return( true );
		}
		else {
			boolean retval = super.equals( obj );
			return( retval );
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
		if( obj == null ) {
			return( -1 );
		}
		else if( obj instanceof IGiKbProtGelCounter rhs ) {
			cmp = super.compareTo( rhs );
			if( cmp != 0 ) {
				return( cmp );
			}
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
		else if( obj instanceof IGiKbProtGelInstructionHPKey rhs ) {
			if( getRequiredRevision() < rhs.getRequiredRevision() ) {
				return( -1 );
			}
			else if( getRequiredRevision() > rhs.getRequiredRevision() ) {
				return( 1 );
			}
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
			if( getRequiredGelInstId() < rhs.getRequiredGelInstId() ) {
				return( -1 );
			}
			else if( getRequiredGelInstId() > rhs.getRequiredGelInstId() ) {
				return( 1 );
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbProtGelCounterH rhs ) {
			cmp = super.compareTo( rhs );
			if( cmp != 0 ) {
				return( cmp );
			}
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
		else if( obj instanceof IGiKbPubGelCounter rhs ) {
			cmp = super.compareTo( rhs );
			if( cmp != 0 ) {
				return( cmp );
			}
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
		else if( obj instanceof IGiKbPubGelInstructionHPKey rhs ) {
			if( getRequiredRevision() < rhs.getRequiredRevision() ) {
				return( -1 );
			}
			else if( getRequiredRevision() > rhs.getRequiredRevision() ) {
				return( 1 );
			}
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
			if( getRequiredGelInstId() < rhs.getRequiredGelInstId() ) {
				return( -1 );
			}
			else if( getRequiredGelInstId() > rhs.getRequiredGelInstId() ) {
				return( 1 );
			}
			return( 0 );
		}
		else if( obj instanceof IGiKbPubGelCounterH rhs ) {
			cmp = super.compareTo( rhs );
			if( cmp != 0 ) {
				return( cmp );
			}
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
			cmp = super.compareTo( obj );
			return( cmp );
		}
	}

	@Override
	public void set( IGiKbProtGelInstruction src ) {
		if( src instanceof GiKbProtBuffGelCounter ) {
			setJustProtGelCounter( (GiKbProtBuffGelCounter)src );
		}
		else {
			throw new CFUnsupportedClassException( getClass(),
				"compareTo",
				"src",
				src,
				"GiKbProtBuffGelCounter" );
		}
	}

	@Override
	public void setGelCounter( IGiKbProtGelCounter src ) {
		super.setGelInstruction( src );
		setJustProtRequiredCounterName(src.getRequiredCounterName());
	}

	@Override
	public void set( IGiKbProtGelInstructionH src ) {
		if( src instanceof IGiKbPubGelCounterH ) {
			setGelCounter( (IGiKbPubGelCounterH)src );
		}
		else {
			throw new CFUnsupportedClassException( getClass(),
					"set",
					"src",
					src,
					"IGiKbPubGelCounterH" );
		}
	}

	@Override
	public void setGelCounter( IGiKbProtGelCounterH src ) {
		super.setGelInstruction( src );
		setJustProtRequiredCounterName(src.getRequiredCounterName());
	}

	@Override
	public void set( IGiKbPubGelInstruction src ) {
		if( src instanceof GiKbPubProtBuffGelCounter ) {
			setJustProtGelCounter( (GiKbPubProtBuffGelCounter)src );
		}
		else {
			throw new CFUnsupportedClassException( getClass(),
				"compareTo",
				"src",
				src,
				"GiKbPubProtBuffGelCounter" );
		}
	}

	@Override
	public void setGelCounter( IGiKbPubGelCounter src ) {
		super.setGelInstruction( src );
		setJustProtRequiredCounterName(src.getRequiredCounterName());
	}

	@Override
	public void set( IGiKbPubGelInstructionH src ) {
		if( src instanceof IGiKbPubGelCounterH ) {
			setGelCounter( (IGiKbPubGelCounterH)src );
		}
		else {
			throw new CFUnsupportedClassException( getClass(),
					"set",
					"src",
					src,
					"IGiKbPubGelCounterH" );
		}
	}

	@Override
	public void setGelCounter( IGiKbPubGelCounterH src ) {
		super.setGelInstruction( src );
		setJustProtRequiredCounterName(src.getRequiredCounterName());
	}

	@Override
	public String getXmlAttrFragment() {
		String ret = super.getXmlAttrFragment()  + "\"" + Long.toString( getRequiredTenantId() ) + "\"" + "\"" + Long.toString( getRequiredGelCacheId() ) + "\"" + "\"" + Long.toString( getRequiredGelInstId() ) + "\"" + "\"" + StringEscapeUtils.escapeXml11( getRequiredCounterName() ) + "\"";
		return( ret );
	}

	@Override
	public String toString() {
		String ret = "<GiKbProtBuffGelCounter" + getXmlAttrFragment() + "/>";
		return( ret );
	}
}
