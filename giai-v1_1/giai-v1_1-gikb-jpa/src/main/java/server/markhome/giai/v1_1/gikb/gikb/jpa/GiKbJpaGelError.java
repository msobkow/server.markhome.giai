// Description: Java 25 JPA implementation of a GelError entity definition object.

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

package server.markhome.giai.v1_1.gikb.gikb.jpa;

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
import server.markhome.giai.v1_1.gikb.gikb.*;

@Entity
@Table(
	name = "gelerror", schema = "GiKb11",
	indexes = {
		@Index(name = "GelErrorIdIdx", columnList = "TenantId, GelCacheId, GelInstId", unique = true)
	}
)
@Inheritance(strategy = InheritanceType.JOINED)
@DiscriminatorValue("43306")
@Transactional(Transactional.TxType.REQUIRED)
@PersistenceContext(unitName = "GiKbPU")
public class GiKbJpaGelError extends GiKbJpaGelBoilerplate
	implements IGiKbGelError
{


	public GiKbJpaGelError() {
		super();
	}

	@Override
	public int getClassCode() {
		return( IGiKbGelError.CLASS_CODE );
	}

	@Override
	public boolean equals( Object obj ) {
		if (obj == null) {
			return( false );
		}
		else if (obj instanceof IGiKbGelError) {
			if (!super.equals(obj)) {
				return( false );
			}
			IGiKbGelError rhs = (IGiKbGelError)obj;
			return( true );
		}
		else if (obj instanceof IGiKbGelErrorH) {
			if (!super.equals(obj)) {
				return( false );
			}
			IGiKbGelErrorH rhs = (IGiKbGelErrorH)obj;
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
		return( hashCode & 0x7fffffff );
	}

	@Override
	public int compareTo( Object obj ) {
		int cmp;
		if (obj == null) {
			return( 1 );
		}
		else if (obj instanceof IGiKbGelError) {
			cmp = super.compareTo(obj);
			if (cmp != 0) {
				return( cmp );
			}
			IGiKbGelError rhs = (IGiKbGelError)obj;
			return( 0 );
		}
		else if( obj instanceof IGiKbGelErrorH ) {
			cmp = super.compareTo(obj);
			if (cmp != 0) {
				return( cmp );
			}
			IGiKbGelErrorH rhs = (IGiKbGelErrorH)obj;
			return( 0 );
		}
		else {
			cmp = super.compareTo(obj);
			return( cmp );
		}
	}

	@Override
	public void set( IGiKbGelInstruction src ) {
		if( src instanceof IGiKbGelError ) {
			setGelError( (IGiKbGelError)src );
		}
		else {
			throw new CFUnsupportedClassException( getClass(),
				"compareTo",
				"src",
				src,
				"GiKbJpaGelError" );
		}
	}

	@Override
	public void setGelError( IGiKbGelError src ) {
		super.setGelBoilerplate( src );
	}

	@Override
	public void set( IGiKbGelInstructionH src ) {
		if( src instanceof IGiKbGelErrorH ) {
			setGelError( (IGiKbGelErrorH)src );
		}
		else {
			throw new CFUnsupportedClassException( getClass(),
					"set",
					"src",
					src,
					"IGiKbGelErrorH" );
		}
	}

	@Override
	public void setGelError( IGiKbGelErrorH src ) {
		super.setGelBoilerplate( src );
	}

	@Override
	public String getXmlAttrFragment() {
		String ret = super.getXmlAttrFragment() 
			+ " RequiredTenantId=" + "\"" + Long.toString( getRequiredTenantId() ) + "\""
			+ " RequiredGelCacheId=" + "\"" + Long.toString( getRequiredGelCacheId() ) + "\""
			+ " RequiredGelInstId=" + "\"" + Long.toString( getRequiredGelInstId() ) + "\"";
		return( ret );
	}

	@Override
	public String toString() {
		String ret = "<GiKbJpaGelError" + getXmlAttrFragment() + "/>";
		return( ret );
	}
}
