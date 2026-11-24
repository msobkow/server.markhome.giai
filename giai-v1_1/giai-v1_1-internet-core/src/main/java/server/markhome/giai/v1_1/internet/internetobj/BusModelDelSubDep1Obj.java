// Description: Java 25 base object instance implementation for DelSubDep1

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

package server.markhome.giai.v1_1.internet.internetobj;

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
import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.internet.internetpub.*;
import server.markhome.giai.v1_1.busmodel.busmodelpub.*;
import server.markhome.giai.v1_1.busmodel.busmodelprot.*;
import server.markhome.giai.v1_1.busmodel.busmodel.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.busmodel.busmodelpubobj.*;
import server.markhome.giai.v1_1.busmodel.busmodelprotobj.*;

public class BusModelDelSubDep1Obj
	extends BusModelDelDepObj
	implements IBusModelDelSubDep1Obj
{
	protected IBusModelDelTopDepObj requiredContainerDelTopDep;
	protected List<IBusModelDelSubDep2Obj> optionalComponentsDelDep;

	public BusModelDelSubDep1Obj() {
		super();
		requiredContainerDelTopDep = null;
	}

	public BusModelDelSubDep1Obj( IBusModelSchemaObj argSchema ) {
		super( argSchema );
		requiredContainerDelTopDep = null;
	}

	@Override
	public int getClassCode() {
		return( ((IBusModelSchemaObj)schema).getDelSubDep1TableObj().getClassCode() );
	}

	@Override
	public String getGenDefName() {
		return( "DelSubDep1" );
	}

	@Override
	public ICFAnyObj getObjScope() {
		IBusModelDelTopDepObj scope = getRequiredContainerDelTopDep();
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
				if( container instanceof IBusModelClusterObj ) {
					break;
				}
				else if( container instanceof IBusModelTenantObj ) {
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
				if( container instanceof IBusModelClusterObj ) {
					break;
				}
				else if( container instanceof IBusModelTenantObj ) {
					break;
				}
				container = container.getObjScope();
			}
		}
		return( container );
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
			if( container instanceof ISecureClusterObj ) {
				container = null;
			}
			else if( container instanceof ISecureTenantObj ) {
				container = null;
			}
			else if( container instanceof IBusModelSchemaDefObj ) {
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
	public IBusModelScopeObj realise() {
		IBusModelDelSubDep1Obj retobj = ((IBusModelSchemaObj)getSchema()).getDelSubDep1TableObj().realiseDelSubDep1(
			(IBusModelDelSubDep1Obj)this );
		return( (IBusModelScopeObj)retobj );
	}

	@Override
	public void forget() {
		((IBusModelSchemaObj)getSchema()).getDelSubDep1TableObj().reallyDeepDisposeDelSubDep1( (IBusModelDelSubDep1Obj)this );
	}

	@Override
	public IBusModelScopeObj read() {
		IBusModelDelSubDep1Obj retobj = ((IBusModelSchemaObj)getSchema()).getDelSubDep1TableObj().readDelSubDep1ByIdIdx( getPKey(), false );
		return( (IBusModelScopeObj)retobj );
	}

	@Override
	public IBusModelScopeObj read( boolean forceRead ) {
		IBusModelDelSubDep1Obj retobj = ((IBusModelSchemaObj)getSchema()).getDelSubDep1TableObj().readDelSubDep1ByIdIdx( getPKey(), forceRead );
		return( (IBusModelScopeObj)retobj );
	}

	@Override
	public IBusModelDelSubDep1TableObj getDelSubDep1Table() {
		return( ((IBusModelSchemaObj)getSchema()).getDelSubDep1TableObj() );
	}

	@Override
	public IBusModelScope getRec() {
		if( rec == null ) {
			if( isNew ) {
				rec = getSchema().getBusModelBackingStore().getBusModelFactory().getFactoryDelSubDep1().newRec();
			}
			else {
				// Read the data rec via the backing store
				rec = getSchema().getBusModelBackingStore().getTableDelSubDep1().readDerivedByIdIdx( ((IBusModelSchemaObj)getSchema()).getAuthorization(),
						getPKey() );
				if( rec != null ) {
					copyRecToPKey();
				}
			}
		}
		return( rec );
	}

	@Override
	public void setRec( IBusModelScope value ) {
		if( ! ( ( value == null ) || ! ( value instanceof IBusModelDelSubDep1 ) ) ) {
			throw new CFUnsupportedClassException( getClass(),
				"setRec",
				"value",
				value,
				"BusModelDelSubDep1Rec" );
		}
		rec = value;
		copyRecToPKey();
		requiredOwnerTenant = null;
		requiredLookupRelation = null;
		optionalLookupDefSchema = null;
		requiredContainerDelTopDep = null;
	}

	@Override
	public IBusModelDelSubDep1 getDelSubDep1Rec() {
		return( (IBusModelDelSubDep1)getRec() );
	}

	@Override
	public IBusModelScopeEditObj beginEdit() {
		if( edit != null ) {
			throw new CFEditAlreadyOpenException( getClass(), "beginEdit" );
		}
		IBusModelDelSubDep1Obj lockobj;
		if( getIsNew() ) {
			lockobj = (IBusModelDelSubDep1Obj)this;
		}
		else {
			lockobj = ((IBusModelSchemaObj)getSchema()).getDelSubDep1TableObj().lockDelSubDep1( getPKey() );
		}
		edit = ((IBusModelSchemaObj)getSchema()).getDelSubDep1TableObj().newEditInstance( lockobj );
		return( (IBusModelScopeEditObj)edit );
	}

	@Override
	public IBusModelDelSubDep1EditObj getEditAsDelSubDep1() {
		return( (IBusModelDelSubDep1EditObj)edit );
	}

	@Override
	public ISecureSecUserObj getCreatedBy() {
		if( createdBy == null ) {
			IBusModelScope rec = getRec();
			createdBy = ((IBusModelSchemaObj)getSchema()).getSecUserTableObj().readSecUserByIdIdx( rec.getCreatedByUserId() );
		}
		return( createdBy );
	}

	@Override
	public LocalDateTime getCreatedAt() {
		return( getRec().getCreatedAt() );
	}

	@Override
	public ISecureSecUserObj getUpdatedBy() {
		if( updatedBy == null ) {
			IBusModelScope rec = getRec();
			updatedBy = ((IBusModelSchemaObj)getSchema()).getSecUserTableObj().readSecUserByIdIdx( rec.getUpdatedByUserId() );
		}
		return( updatedBy );
	}

	@Override
	public LocalDateTime getUpdatedAt() {
		return( getRec().getUpdatedAt() );
	}

	@Override
	public ICFKeyHash256 getRequiredId() {
		return( getPKey() );
	}

	@Override
	public IBusModelDelTopDepObj getRequiredContainerDelTopDep() {
		return( getRequiredContainerDelTopDep( false ) );
	}

	@Override
	public IBusModelDelTopDepObj getRequiredContainerDelTopDep( boolean forceRead ) {
		if( ( requiredContainerDelTopDep == null ) || forceRead ) {
			boolean anyMissing = false;
			if( ! anyMissing ) {
				requiredContainerDelTopDep = ((IBusModelSchemaObj)getSchema()).getDelTopDepTableObj().readDelTopDepByIdIdx( getDelSubDep1Rec().getRequiredDelTopDepId(), forceRead );
			}
		}
		return( requiredContainerDelTopDep );
	}

	@Override
	public List<IBusModelDelSubDep2Obj> getOptionalComponentsDelDep() {
		List<IBusModelDelSubDep2Obj> retval;
		retval = ((IBusModelSchemaObj)getSchema()).getDelSubDep2TableObj().readDelSubDep2ByContDelDep1Idx( getPKey(),
			false );
		return( retval );
	}

	@Override
	public List<IBusModelDelSubDep2Obj> getOptionalComponentsDelDep( boolean forceRead ) {
		List<IBusModelDelSubDep2Obj> retval;
		retval = ((IBusModelSchemaObj)getSchema()).getDelSubDep2TableObj().readDelSubDep2ByContDelDep1Idx( getPKey(),
			forceRead );
		return( retval );
	}

	@Override
	public ICFKeyHash256 getRequiredDelTopDepId() {
		return( getDelSubDep1Rec().getRequiredDelTopDepId() );
	}

	@Override
	public String getRequiredName() {
		return( getDelSubDep1Rec().getRequiredName() );
	}
}
