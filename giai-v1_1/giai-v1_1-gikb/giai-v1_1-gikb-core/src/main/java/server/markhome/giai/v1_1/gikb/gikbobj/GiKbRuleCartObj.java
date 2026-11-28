// Description: Java 25 base object instance implementation for RuleCart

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

public class GiKbRuleCartObj
	implements IGiKbRuleCartObj
{
	protected boolean isNew;
	protected IGiKbRuleCartEditObj edit;
	protected IGiKbSchemaObj schema;
	protected IGiKbRuleCartPKey pKey;
	protected IGiKbRuleCart rec;
	protected IGiKbTenantObj requiredContainerTenant;
	protected List<IGiKbGenItemObj> optionalComponentsRule;

	public GiKbRuleCartObj() {
		isNew = true;
		requiredContainerTenant = null;
	}

	public GiKbRuleCartObj( IGiKbSchemaObj argSchema ) {
		schema = argSchema;
		isNew = true;
		edit = null;
		requiredContainerTenant = null;
	}

	@Override
	public int getClassCode() {
		return( ((IGiKbSchemaObj)schema).getRuleCartTableObj().getClassCode() );
	}

	@Override
	public String getGenDefName() {
		return( "RuleCart" );
	}

	@Override
	public ICFAnyObj getObjScope() {
		IGiKbTenantObj scope = getRequiredContainerTenant();
		return( scope );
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
	public IGiKbRuleCartObj realise() {
		IGiKbRuleCartObj retobj = ((IGiKbSchemaObj)getSchema()).getRuleCartTableObj().realiseRuleCart(
			(IGiKbRuleCartObj)this );
		return( (IGiKbRuleCartObj)retobj );
	}

	@Override
	public void forget() {
		((IGiKbSchemaObj)getSchema()).getRuleCartTableObj().reallyDeepDisposeRuleCart( (IGiKbRuleCartObj)this );
	}

	@Override
	public IGiKbRuleCartObj read() {
		IGiKbRuleCartObj retobj = ((IGiKbSchemaObj)getSchema()).getRuleCartTableObj().readRuleCartByIdIdx( getPKey().getRequiredTenantId(),
			getPKey().getRequiredId(), false );
		return( (IGiKbRuleCartObj)retobj );
	}

	@Override
	public IGiKbRuleCartObj read( boolean forceRead ) {
		IGiKbRuleCartObj retobj = ((IGiKbSchemaObj)getSchema()).getRuleCartTableObj().readRuleCartByIdIdx( getPKey().getRequiredTenantId(),
			getPKey().getRequiredId(), forceRead );
		return( (IGiKbRuleCartObj)retobj );
	}

	@Override
	public IGiKbRuleCartTableObj getRuleCartTable() {
		return( ((IGiKbSchemaObj)getSchema()).getRuleCartTableObj() );
	}

	@Override
	public IGiKbSchemaObj getSchema() {
		return( schema );
	}

	@Override
	public void setSchema( IGiKbSchemaObj value ) {
		schema = value;
	}

	@Override
	public IGiKbRuleCart getRec() {
		if( rec == null ) {
			if( isNew ) {
				rec = getSchema().getGiKbBackingStore().getGiKbFactory().getFactoryRuleCart().newRec();
			}
			else {
				// Read the data rec via the backing store
				rec = getSchema().getGiKbBackingStore().getTableRuleCart().readDerivedByIdIdx( ((IGiKbSchemaObj)getSchema()).getAuthorization(),
						getPKey().getRequiredTenantId(),
						getPKey().getRequiredId() );
				if( rec != null ) {
					copyRecToPKey();
				}
			}
		}
		return( rec );
	}

	@Override
	public void setRec( IGiKbRuleCart value ) {
		if( ! ( ( value == null ) || ! ( value instanceof IGiKbRuleCart ) ) ) {
			throw new CFUnsupportedClassException( getClass(),
				"setRec",
				"value",
				value,
				"GiKbRuleCartRec" );
		}
		rec = value;
		copyRecToPKey();
		requiredContainerTenant = null;
	}

	@Override
	public IGiKbRuleCart getRuleCartRec() {
		return( (IGiKbRuleCart)getRec() );
	}

	@Override
	public IGiKbRuleCartPKey getPKey() {
		if( pKey == null ) {
			pKey = getSchema().getGiKbBackingStore().getGiKbFactory().getFactoryRuleCart().newPKey();
		}
		return( pKey );
	}

	@Override
	public void setPKey( IGiKbRuleCartPKey value ) {
		if( pKey != value ) {
			pKey = value;
			copyPKeyToRec();
		}
	}

	@Override
	public boolean getIsNew() {
		return( isNew );
	}

	@Override
	public void setIsNew( boolean value ) {
		isNew = value;
	}

	@Override
	public IGiKbRuleCartEditObj beginEdit() {
		if( edit != null ) {
			throw new CFEditAlreadyOpenException( getClass(), "beginEdit" );
		}
		IGiKbRuleCartObj lockobj;
		if( getIsNew() ) {
			lockobj = (IGiKbRuleCartObj)this;
		}
		else {
			lockobj = ((IGiKbSchemaObj)getSchema()).getRuleCartTableObj().lockRuleCart( getPKey() );
		}
		edit = ((IGiKbSchemaObj)getSchema()).getRuleCartTableObj().newEditInstance( lockobj );
		return( (IGiKbRuleCartEditObj)edit );
	}

	@Override
	public void endEdit() {
		edit = null;
	}

	@Override
	public IGiKbRuleCartEditObj getEdit() {
		return( edit );
	}

	@Override
	public IGiKbRuleCartEditObj getEditAsRuleCart() {
		return( (IGiKbRuleCartEditObj)edit );
	}

	@Override
	public long getRequiredTenantId() {
		return( getPKey().getRequiredTenantId() );
	}

	@Override
	public long getRequiredId() {
		return( getPKey().getRequiredId() );
	}

	@Override
	public IGiKbTenantObj getRequiredContainerTenant() {
		return( getRequiredContainerTenant( false ) );
	}

	@Override
	public IGiKbTenantObj getRequiredContainerTenant( boolean forceRead ) {
		if( ( requiredContainerTenant == null ) || forceRead ) {
			boolean anyMissing = false;
			if( ! anyMissing ) {
				requiredContainerTenant = ((IGiKbSchemaObj)getSchema()).getTenantTableObj().readTenantByIdIdx( getPKey().getRequiredTenantId(), forceRead );
			}
		}
		return( requiredContainerTenant );
	}

	@Override
	public List<IGiKbGenItemObj> getOptionalComponentsRule() {
		List<IGiKbGenItemObj> retval;
		retval = ((IGiKbSchemaObj)getSchema()).getGenItemTableObj().readGenItemByCartIdx( getPKey().getRequiredTenantId(),
			getPKey().getRequiredId(),
			false );
		return( retval );
	}

	@Override
	public List<IGiKbGenItemObj> getOptionalComponentsRule( boolean forceRead ) {
		List<IGiKbGenItemObj> retval;
		retval = ((IGiKbSchemaObj)getSchema()).getGenItemTableObj().readGenItemByCartIdx( getPKey().getRequiredTenantId(),
			getPKey().getRequiredId(),
			forceRead );
		return( retval );
	}

	@Override
	public String getRequiredName() {
		return( getRuleCartRec().getRequiredName() );
	}

	@Override
	public String getOptionalDescr() {
		return( getRuleCartRec().getOptionalDescr() );
	}

	@Override
	public String getOptionalRevisionString() {
		return( getRuleCartRec().getOptionalRevisionString() );
	}

	@Override
	public void copyPKeyToRec() {
		if( rec != null ) {
			rec.getPKey().setRequiredTenantId(getPKey().getRequiredTenantId());
			rec.getPKey().setRequiredId(getPKey().getRequiredId());
		}
		if( edit != null ) {
			edit.copyPKeyToRec();
		}
	}

	@Override
	public void copyRecToPKey() {
		if( rec != null ) {
			getPKey().setRequiredTenantId(rec.getPKey().getRequiredTenantId());
			getPKey().setRequiredId(rec.getPKey().getRequiredId());
		}
	}
}
