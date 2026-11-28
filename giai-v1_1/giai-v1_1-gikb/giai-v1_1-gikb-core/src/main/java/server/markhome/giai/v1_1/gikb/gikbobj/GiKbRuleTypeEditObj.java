// Description: Java 25 edit object instance implementation for GiKb RuleType.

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

package server.markhome.giai.v1_1.gikb.gikbobj;

import java.math.*;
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
import server.markhome.giai.v1_1.gikb.gikbprot.*;
import server.markhome.giai.v1_1.gikb.gikb.*;
import server.markhome.giai.v1_1.gikb.gikbpubobj.*;
import server.markhome.giai.v1_1.gikb.gikbprotobj.*;

public class GiKbRuleTypeEditObj
	implements IGiKbRuleTypeEditObj
{
	protected IGiKbRuleTypeObj orig;
	protected IGiKbRuleType rec;

	public GiKbRuleTypeEditObj( IGiKbRuleTypeObj argOrig ) {
		orig = argOrig;
		getRec();
		IGiKbRuleType origRec = orig.getRec();
		rec.set( origRec );
	}

	@Override
	public int getClassCode() {
		return( ((IGiKbSchemaObj)orig.getSchema()).getRuleTypeTableObj().getClassCode() );
	}

	@Override
	public String getGenDefName() {
		return( "RuleType" );
	}

	@Override
	public ICFAnyObj getObjScope() {
		return( null );
	}

	@Override
	public String getObjName() {
		String objName;
		objName = getRequiredName();
		return( objName );
	}

	@Override
	public ICFAnyObj getObjQualifier( Class qualifyingClass ) {
		ICFAnyObj container = this;
		if( qualifyingClass != null ) {
			while( container != null ) {
				if( container instanceof IGiKbClusterObj ) {
					break;
				}
				else if( container instanceof IGiKbTenantObj ) {
					break;
				}
				else if( qualifyingClass.isInstance( container ) ) {
					break;
				}
				container = container.getObjScope();
			}
		}
		else {
			while( container != null ) {
				if( container instanceof IGiKbClusterObj ) {
					break;
				}
				else if( container instanceof IGiKbTenantObj ) {
					break;
				}
				container = container.getObjScope();
			}
		}
		return( container );
	}

	@Override
	public ICFAnyObj getNamedObject( Class qualifyingClass, String objName ) {
		ICFAnyObj topContainer = getObjQualifier( qualifyingClass );
		if( topContainer == null ) {
			return( null );
		}
		ICFAnyObj namedObject = topContainer.getNamedObject( objName );
		return( namedObject );
	}

	@Override
	public ICFAnyObj getNamedObject( String objName ) {
		String nextName;
		String remainingName;
		ICFAnyObj subObj = null;
		ICFAnyObj retObj;
		int nextDot = objName.indexOf( '.' );
		if( nextDot >= 0 ) {
			nextName = objName.substring( 0, nextDot );
			remainingName = objName.substring( nextDot + 1 );
		}
		else {
			nextName = objName;
			remainingName = null;
		}
		if( remainingName == null ) {
			retObj = subObj;
		}
		else if( subObj == null ) {
			retObj = null;
		}
		else {
			retObj = subObj.getNamedObject( remainingName );
		}
		return( retObj );
	}

	@Override
	public String getObjQualifiedName() {
		String qualName = getObjName();
		ICFAnyObj container = getObjScope();
		String containerName;
		while( container != null ) {
			if( container instanceof IGiKbClusterObj ) {
				container = null;
			}
			else if( container instanceof IGiKbTenantObj ) {
				container = null;
			}
			else {
				containerName = container.getObjName();
				qualName = containerName + "." + qualName;
				container = container.getObjScope();
			}
		}
		return( qualName );
	}

	@Override
	public String getObjFullName() {
		String fullName = getObjName();
		ICFAnyObj container = getObjScope();
		String containerName;
		while( container != null ) {
			if( container instanceof IGiKbClusterObj ) {
				container = null;
			}
			else if( container instanceof IGiKbTenantObj ) {
				container = null;
			}
			else {
				containerName = container.getObjName();
				fullName = containerName + "." + fullName;
				container = container.getObjScope();
			}
		}
		return( fullName );
	}

	@Override
	public IGiKbRuleTypeObj realise() {
		// We realise this so that it's record will get copied to orig during realization
		IGiKbRuleTypeObj retobj = getSchema().getRuleTypeTableObj().realiseRuleType( (IGiKbRuleTypeObj)this );
		return( retobj );
	}

	@Override
	public void forget() {
		getOrigAsRuleType().forget();
	}

	@Override
	public IGiKbRuleTypeObj read() {
		IGiKbRuleTypeObj retval = getOrigAsRuleType().read();
		if( retval != orig ) {
			throw new CFStaleCacheDetectedException( getClass(),	"read" );
		}
		copyOrigToRec();
		return( retval );
	}

	@Override
	public IGiKbRuleTypeObj read( boolean forceRead ) {
		IGiKbRuleTypeObj retval = getOrigAsRuleType().read( forceRead );
		if( retval != orig ) {
			throw new CFStaleCacheDetectedException( getClass(),	"read" );
		}
		copyOrigToRec();
		return( retval );
	}

	@Override
	public IGiKbRuleTypeObj create() {
		copyRecToOrig();
		IGiKbRuleTypeObj retobj = ((IGiKbSchemaObj)getOrigAsRuleType().getSchema()).getRuleTypeTableObj().createRuleType( getOrigAsRuleType() );
		if( retobj == getOrigAsRuleType() ) {
			copyOrigToRec();
		}
		return( retobj );
	}

	@Override
	public GiKbRuleTypeEditObj update() {
		getSchema().getRuleTypeTableObj().updateRuleType( (IGiKbRuleTypeObj)this );
		return( null );
	}

	@Override
	public GiKbRuleTypeEditObj deleteInstance() {
		if( getIsNew() ) {
			throw new CFCannotDeleteNewInstanceException( getClass(), "delete" );
		}
		getSchema().getRuleTypeTableObj().deleteRuleType( getOrigAsRuleType() );
		return( null );
	}

	@Override
	public IGiKbRuleTypeTableObj getRuleTypeTable() {
		return( orig.getSchema().getRuleTypeTableObj() );
	}

	@Override
	public IGiKbRuleTypeEditObj getEdit() {
		return( (IGiKbRuleTypeEditObj)this );
	}

	@Override
	public IGiKbRuleTypeEditObj getEditAsRuleType() {
		return( (IGiKbRuleTypeEditObj)this );
	}

	@Override
	public IGiKbRuleTypeEditObj beginEdit() {
		throw new CFEditAlreadyOpenException( getClass(), "beginEdit" );
	}

	@Override
	public void endEdit() {
		orig.endEdit();
	}

	@Override
	public IGiKbRuleTypeObj getOrig() {
		return( orig );
	}

	@Override
	public IGiKbRuleTypeObj getOrigAsRuleType() {
		return( (IGiKbRuleTypeObj)orig );
	}

	@Override
	public IGiKbSchemaObj getSchema() {
		return( orig.getSchema() );
	}

	@Override
	public void setSchema( IGiKbSchemaObj value ) {
		orig.setSchema(value);
	}

	@Override
	public IGiKbRuleType getRec() {
		if( rec == null ) {
			rec = getOrigAsRuleType().getSchema().getGiKbBackingStore().getGiKbFactory().getFactoryRuleType().newRec();
			rec.set( orig.getRec() );
		}
		return( rec );
	}

	@Override
	public void setRec( IGiKbRuleType value ) {
		if( rec != value ) {
			rec = value;
		}
	}

	@Override
	public IGiKbRuleType getRuleTypeRec() {
		return( (IGiKbRuleType)getRec() );
	}

	@Override
	public $implCommaIJavaOptAtomType$ getPKey() {
		return( orig.getPKey() );
	}

	@Override
	public void setPKey( $implCommaIJavaOptAtomType$ value ) {
		orig.setPKey( value );
		copyPKeyToRec();
	}

	@Override
	public boolean getIsNew() {
		return( orig.getIsNew() );
	}

	@Override
	public void setIsNew( boolean value ) {
		orig.setIsNew( value );
	}

	@Override
	public short getRequiredId() {
		return( getPKey() );
	}

	@Override
	public void setRequiredId(short value) {
		if (getPKey() != value) {
			setPKey(value);
		}
	}

	@Override
	public String getRequiredName() {
		return( getRuleTypeRec().getRequiredName() );
	}

	@Override
	public void setRequiredName( String value ) {
		if( getRuleTypeRec().getRequiredName() != value ) {
			getRuleTypeRec().setRequiredName( value );
		}
	}

	@Override
	public void copyPKeyToRec() {
		if( rec != null ) {
			if (getPKey() != rec.getPKey()) {
				rec.setPKey(getPKey());
			}
		}
	}

	@Override
	public void copyRecToPKey() {
		if( rec != null ) {
			if (getPKey() != rec.getPKey()) {
				setPKey(rec.getPKey());
			}
		}
	}

	@Override
	public void copyRecToOrig() {
		IGiKbRuleType origRec = getOrigAsRuleType().getRuleTypeRec();
		IGiKbRuleType myRec = getRuleTypeRec();
		origRec.set( myRec );
	}

	@Override
	public void copyOrigToRec() {
		IGiKbRuleType origRec = getOrigAsRuleType().getRuleTypeRec();
		IGiKbRuleType myRec = getRuleTypeRec();
		myRec.set( origRec );
	}
}
