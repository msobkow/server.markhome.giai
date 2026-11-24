// Description: Java 25 implementation of a SecGrpInc primary key buffer object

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

/*
 *	GiKbBuffSecGrpIncPKey Primary Key for SecGrpInc buffers
 *		requiredClusterId	Required object attribute ClusterId.
 *		requiredSecGrpIncId	Required object attribute SecGrpIncId.
 */
public class GiKbBuffSecGrpIncPKey
	implements IGiKbSecGrpIncPKey, Comparable<Object>, Serializable
{
	protected long requiredClusterId;
	protected long requiredSecGrpIncId;

	public GiKbBuffSecGrpIncPKey() {
		requiredClusterId = IGiKbPubSecGrpInc.CLUSTERID_INIT_VALUE;
		requiredSecGrpIncId = IGiKbPubSecGrpInc.SECGRPINCID_INIT_VALUE;
	}

	@Override
	public long getRequiredClusterId() {
		return(requiredClusterId);
	}

	@Override
	public void setRequiredClusterId( long value ) {
		if( value < IGiKbPubSecGrpInc.CLUSTERID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setRequiredClusterId",
				1,
				"value",
				value,
				IGiKbPubSecGrpInc.CLUSTERID_MIN_VALUE );
		}
		requiredClusterId = value;
	}

	@Override
	public long getRequiredSecGrpIncId() {
		return(requiredSecGrpIncId);
	}

	@Override
	public void setRequiredSecGrpIncId( long value ) {
		if( value < IGiKbPubSecGrpInc.SECGRPINCID_MIN_VALUE ) {
			throw new CFArgumentUnderflowException( getClass(),
				"setRequiredSecGrpIncId",
				1,
				"value",
				value,
				IGiKbPubSecGrpInc.SECGRPINCID_MIN_VALUE );
		}
		requiredSecGrpIncId = value;
	}

	@Override
	public boolean equals( Object obj ) {
		if (obj == null) {
			return( false );
		}
		else if(obj == this) {
			return( true );
		}
		else if (obj instanceof IGiKbSecGrpIncPKey rhs) {
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			if( getRequiredSecGrpIncId() != rhs.getRequiredSecGrpIncId() ) {
				return( false );
			}
			return( true );
		}
		else if (obj instanceof IGiKbSecGrpIncHPKey rhs) {
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			if( getRequiredSecGrpIncId() != rhs.getRequiredSecGrpIncId() ) {
				return( false );
			}
			return( true );
		}
		else if (obj instanceof IGiKbSecGrpInc rhs) {
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			if( getRequiredSecGrpIncId() != rhs.getRequiredSecGrpIncId() ) {
				return( false );
			}
			return( true );
		}
		else if (obj instanceof IGiKbSecGrpIncH rhs) {
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			if( getRequiredSecGrpIncId() != rhs.getRequiredSecGrpIncId() ) {
				return( false );
			}
			return( true );
		}
		else if (obj instanceof IGiKbProtSecGrpIncPKey rhs) {
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			if( getRequiredSecGrpIncId() != rhs.getRequiredSecGrpIncId() ) {
				return( false );
			}
			return( true );
		}
		else if (obj instanceof IGiKbProtSecGrpIncHPKey rhs) {
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			if( getRequiredSecGrpIncId() != rhs.getRequiredSecGrpIncId() ) {
				return( false );
			}
			return( true );
		}
		else if (obj instanceof IGiKbProtSecGrpInc rhs) {
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			if( getRequiredSecGrpIncId() != rhs.getRequiredSecGrpIncId() ) {
				return( false );
			}
			return( true );
		}
		else if (obj instanceof IGiKbProtSecGrpIncH rhs) {
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			if( getRequiredSecGrpIncId() != rhs.getRequiredSecGrpIncId() ) {
				return( false );
			}
			return( true );
		}
		else if (obj instanceof IGiKbPubSecGrpIncPKey rhs) {
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			if( getRequiredSecGrpIncId() != rhs.getRequiredSecGrpIncId() ) {
				return( false );
			}
			return( true );
		}
		else if (obj instanceof IGiKbPubSecGrpIncHPKey rhs) {
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			if( getRequiredSecGrpIncId() != rhs.getRequiredSecGrpIncId() ) {
				return( false );
			}
			return( true );
		}
		else if (obj instanceof IGiKbPubSecGrpInc rhs) {
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			if( getRequiredSecGrpIncId() != rhs.getRequiredSecGrpIncId() ) {
				return( false );
			}
			return( true );
		}
		else if (obj instanceof IGiKbPubSecGrpIncH rhs) {
			if( getRequiredClusterId() != rhs.getRequiredClusterId() ) {
				return( false );
			}
			if( getRequiredSecGrpIncId() != rhs.getRequiredSecGrpIncId() ) {
				return( false );
			}
			return( true );
		}
		else {
			return( false );
		}
	}

	@Override
	public int hashCode() {
		int hashCode = 0;
		hashCode = hashCode + (int)( getRequiredClusterId() );
		hashCode = hashCode + (int)( getRequiredSecGrpIncId() );
		return( hashCode & 0x7fffffff );
	}

	@Override
	public int compareTo( Object obj ) {
		int cmp;
		if (obj == null) {
			return( 1 );
		}
		else if (obj == this) {
			return( 0 );
		}
		else if (obj instanceof IGiKbSecGrpIncPKey rhs) {
			if( getRequiredClusterId() < rhs.getRequiredClusterId() ) {
				return( -1 );
			}
			else if( getRequiredClusterId() > rhs.getRequiredClusterId() ) {
				return( 1 );
			}
			if( getRequiredSecGrpIncId() < rhs.getRequiredSecGrpIncId() ) {
				return( -1 );
			}
			else if( getRequiredSecGrpIncId() > rhs.getRequiredSecGrpIncId() ) {
				return( 1 );
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbSecGrpIncHPKey rhs) {
			if( getRequiredClusterId() < rhs.getRequiredClusterId() ) {
				return( -1 );
			}
			else if( getRequiredClusterId() > rhs.getRequiredClusterId() ) {
				return( 1 );
			}
			if( getRequiredSecGrpIncId() < rhs.getRequiredSecGrpIncId() ) {
				return( -1 );
			}
			else if( getRequiredSecGrpIncId() > rhs.getRequiredSecGrpIncId() ) {
				return( 1 );
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbSecGrpInc rhs) {
			if( getRequiredClusterId() < rhs.getRequiredClusterId() ) {
				return( -1 );
			}
			else if( getRequiredClusterId() > rhs.getRequiredClusterId() ) {
				return( 1 );
			}
			if( getRequiredSecGrpIncId() < rhs.getRequiredSecGrpIncId() ) {
				return( -1 );
			}
			else if( getRequiredSecGrpIncId() > rhs.getRequiredSecGrpIncId() ) {
				return( 1 );
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbSecGrpIncH rhs) {
			if( getRequiredClusterId() < rhs.getRequiredClusterId() ) {
				return( -1 );
			}
			else if( getRequiredClusterId() > rhs.getRequiredClusterId() ) {
				return( 1 );
			}
			if( getRequiredSecGrpIncId() < rhs.getRequiredSecGrpIncId() ) {
				return( -1 );
			}
			else if( getRequiredSecGrpIncId() > rhs.getRequiredSecGrpIncId() ) {
				return( 1 );
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbProtSecGrpIncPKey rhs) {
			if( getRequiredClusterId() < rhs.getRequiredClusterId() ) {
				return( -1 );
			}
			else if( getRequiredClusterId() > rhs.getRequiredClusterId() ) {
				return( 1 );
			}
			if( getRequiredSecGrpIncId() < rhs.getRequiredSecGrpIncId() ) {
				return( -1 );
			}
			else if( getRequiredSecGrpIncId() > rhs.getRequiredSecGrpIncId() ) {
				return( 1 );
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbProtSecGrpIncHPKey rhs) {
			if( getRequiredClusterId() < rhs.getRequiredClusterId() ) {
				return( -1 );
			}
			else if( getRequiredClusterId() > rhs.getRequiredClusterId() ) {
				return( 1 );
			}
			if( getRequiredSecGrpIncId() < rhs.getRequiredSecGrpIncId() ) {
				return( -1 );
			}
			else if( getRequiredSecGrpIncId() > rhs.getRequiredSecGrpIncId() ) {
				return( 1 );
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbProtSecGrpInc rhs) {
			if( getRequiredClusterId() < rhs.getRequiredClusterId() ) {
				return( -1 );
			}
			else if( getRequiredClusterId() > rhs.getRequiredClusterId() ) {
				return( 1 );
			}
			if( getRequiredSecGrpIncId() < rhs.getRequiredSecGrpIncId() ) {
				return( -1 );
			}
			else if( getRequiredSecGrpIncId() > rhs.getRequiredSecGrpIncId() ) {
				return( 1 );
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbProtSecGrpIncH rhs) {
			if( getRequiredClusterId() < rhs.getRequiredClusterId() ) {
				return( -1 );
			}
			else if( getRequiredClusterId() > rhs.getRequiredClusterId() ) {
				return( 1 );
			}
			if( getRequiredSecGrpIncId() < rhs.getRequiredSecGrpIncId() ) {
				return( -1 );
			}
			else if( getRequiredSecGrpIncId() > rhs.getRequiredSecGrpIncId() ) {
				return( 1 );
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbPubSecGrpIncPKey rhs) {
			if( getRequiredClusterId() < rhs.getRequiredClusterId() ) {
				return( -1 );
			}
			else if( getRequiredClusterId() > rhs.getRequiredClusterId() ) {
				return( 1 );
			}
			if( getRequiredSecGrpIncId() < rhs.getRequiredSecGrpIncId() ) {
				return( -1 );
			}
			else if( getRequiredSecGrpIncId() > rhs.getRequiredSecGrpIncId() ) {
				return( 1 );
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbPubSecGrpIncHPKey rhs) {
			if( getRequiredClusterId() < rhs.getRequiredClusterId() ) {
				return( -1 );
			}
			else if( getRequiredClusterId() > rhs.getRequiredClusterId() ) {
				return( 1 );
			}
			if( getRequiredSecGrpIncId() < rhs.getRequiredSecGrpIncId() ) {
				return( -1 );
			}
			else if( getRequiredSecGrpIncId() > rhs.getRequiredSecGrpIncId() ) {
				return( 1 );
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbPubSecGrpInc rhs) {
			if( getRequiredClusterId() < rhs.getRequiredClusterId() ) {
				return( -1 );
			}
			else if( getRequiredClusterId() > rhs.getRequiredClusterId() ) {
				return( 1 );
			}
			if( getRequiredSecGrpIncId() < rhs.getRequiredSecGrpIncId() ) {
				return( -1 );
			}
			else if( getRequiredSecGrpIncId() > rhs.getRequiredSecGrpIncId() ) {
				return( 1 );
			}
			return( 0 );
		}
		else if (obj instanceof IGiKbPubSecGrpIncH rhs) {
			if( getRequiredClusterId() < rhs.getRequiredClusterId() ) {
				return( -1 );
			}
			else if( getRequiredClusterId() > rhs.getRequiredClusterId() ) {
				return( 1 );
			}
			if( getRequiredSecGrpIncId() < rhs.getRequiredSecGrpIncId() ) {
				return( -1 );
			}
			else if( getRequiredSecGrpIncId() > rhs.getRequiredSecGrpIncId() ) {
				return( 1 );
			}
			return( 0 );
		}
		return( 0 );
	}

	@Override
	public String getXmlAttrFragment() {
		String ret = "" 
			+ " RequiredClusterId=" + "\"" + Long.toString( getRequiredClusterId() ) + "\""
			+ " RequiredSecGrpIncId=" + "\"" + Long.toString( getRequiredSecGrpIncId() ) + "\"";
		return( ret );
	}

	@Override
	public String toString() {
		String ret = "<GiKbSecGrpIncPKey" + getXmlAttrFragment() + "/>";
		return( ret );
	}
}
