// Description: Java 25 base object instance implementation for GelPop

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
import com.github.msobkow.cfcore.MssCF.MssCFEngine;
import com.github.msobkow.cfcore.MssCF.MssCFGenContext;

public class GiKbGelPopObj
	extends GiKbGelInstructionObj
	implements IGiKbGelPopObj
{
	protected IGiKbGelInstructionObj optionalLookupRemainder;

	public GiKbGelPopObj() {
		super();
		optionalLookupRemainder = null;
	}

	public GiKbGelPopObj( IGiKbSchemaObj argSchema ) {
		super( argSchema );
		optionalLookupRemainder = null;
	}

	@Override
	public int getClassCode() {
		return( ((IGiKbSchemaObj)schema).getGelPopTableObj().getClassCode() );
	}

	@Override
	public String getGenDefName() {
		return( "GelPop" );
	}

	@Override
	public ICFAnyObj getObjScope() {
		return( super.getObjScope() );
	}

	@Override
	public String getObjName() {
		String objName;
		long val = rec.getRequiredGelInstId();
		objName = Long.toString( val );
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
	public IGiKbGelInstructionObj realise() {
		IGiKbGelPopObj retobj = ((IGiKbSchemaObj)getSchema()).getGelPopTableObj().realiseGelPop(
			(IGiKbGelPopObj)this );
		return( (IGiKbGelInstructionObj)retobj );
	}

	@Override
	public void forget() {
		((IGiKbSchemaObj)getSchema()).getGelPopTableObj().reallyDeepDisposeGelPop( (IGiKbGelPopObj)this );
	}

	@Override
	public IGiKbGelInstructionObj read() {
		IGiKbGelPopObj retobj = ((IGiKbSchemaObj)getSchema()).getGelPopTableObj().readGelPopByPIdx( getPKey().getRequiredTenantId(),
			getPKey().getRequiredGelCacheId(),
			getPKey().getRequiredGelInstId(), false );
		return( (IGiKbGelInstructionObj)retobj );
	}

	@Override
	public IGiKbGelInstructionObj read( boolean forceRead ) {
		IGiKbGelPopObj retobj = ((IGiKbSchemaObj)getSchema()).getGelPopTableObj().readGelPopByPIdx( getPKey().getRequiredTenantId(),
			getPKey().getRequiredGelCacheId(),
			getPKey().getRequiredGelInstId(), forceRead );
		return( (IGiKbGelInstructionObj)retobj );
	}

	@Override
	public IGiKbGelPopTableObj getGelPopTable() {
		return( ((IGiKbSchemaObj)getSchema()).getGelPopTableObj() );
	}

	@Override
	public IGiKbGelInstruction getRec() {
		if( rec == null ) {
			if( isNew ) {
				rec = getSchema().getGiKbBackingStore().getGiKbFactory().getFactoryGelPop().newRec();
			}
			else {
				// Read the data rec via the backing store
				rec = getSchema().getGiKbBackingStore().getTableGelPop().readDerivedByPIdx( ((IGiKbSchemaObj)getSchema()).getAuthorization(),
						getPKey().getRequiredTenantId(),
						getPKey().getRequiredGelCacheId(),
						getPKey().getRequiredGelInstId() );
				if( rec != null ) {
					copyRecToPKey();
				}
			}
		}
		return( rec );
	}

	@Override
	public void setRec( IGiKbGelInstruction value ) {
		if( ! ( ( value == null ) || ! ( value instanceof IGiKbGelPop ) ) ) {
			throw new CFUnsupportedClassException( getClass(),
				"setRec",
				"value",
				value,
				"GiKbGelPopRec" );
		}
		rec = value;
		copyRecToPKey();
		requiredOwnerTenant = null;
		requiredContainerGelCache = null;
		optionalLookupChainInst = null;
		optionalLookupRemainder = null;
	}

	@Override
	public IGiKbGelPop getGelPopRec() {
		return( (IGiKbGelPop)getRec() );
	}

	@Override
	public IGiKbGelInstructionEditObj beginEdit() {
		if( edit != null ) {
			throw new CFEditAlreadyOpenException( getClass(), "beginEdit" );
		}
		IGiKbGelPopObj lockobj;
		if( getIsNew() ) {
			lockobj = (IGiKbGelPopObj)this;
		}
		else {
			lockobj = ((IGiKbSchemaObj)getSchema()).getGelPopTableObj().lockGelPop( getPKey() );
		}
		edit = ((IGiKbSchemaObj)getSchema()).getGelPopTableObj().newEditInstance( lockobj );
		return( (IGiKbGelInstructionEditObj)edit );
	}

	@Override
	public IGiKbGelPopEditObj getEditAsGelPop() {
		return( (IGiKbGelPopEditObj)edit );
	}

	@Override
	public long getRequiredTenantId() {
		return( getPKey().getRequiredTenantId() );
	}

	@Override
	public long getRequiredGelCacheId() {
		return( getPKey().getRequiredGelCacheId() );
	}

	@Override
	public long getRequiredGelInstId() {
		return( getPKey().getRequiredGelInstId() );
	}

	@Override
	public IGiKbGelInstructionObj getOptionalLookupRemainder() {
		return( getOptionalLookupRemainder( false ) );
	}

	@Override
	public IGiKbGelInstructionObj getOptionalLookupRemainder( boolean forceRead ) {
		if( ( optionalLookupRemainder == null ) || forceRead ) {
			boolean anyMissing = false;
			if( getGelPopRec().getOptionalRemainderTenantId() == null ) {
				anyMissing = true;
			}
			if( getGelPopRec().getOptionalRemainderInstId() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				optionalLookupRemainder = ((IGiKbSchemaObj)getSchema()).getGelInstructionTableObj().readGelInstructionByPIdx( getGelPopRec().getOptionalRemainderTenantId(),
					getGelPopRec().getRequiredRemainderGelCacheId(),
					getGelPopRec().getOptionalRemainderInstId(), forceRead );
			}
		}
		return( optionalLookupRemainder );
	}

	@Override
	public String getRequiredGoalTypeName() {
		return( getGelPopRec().getRequiredGoalTypeName() );
	}

	@Override
	public Long getOptionalRemainderTenantId() {
		return( getGelPopRec().getOptionalRemainderTenantId() );
	}

	@Override
	public long getRequiredRemainderGelCacheId() {
		return( getGelPopRec().getRequiredRemainderGelCacheId() );
	}

	@Override
	public Long getOptionalRemainderInstId() {
		return( getGelPopRec().getOptionalRemainderInstId() );
	}

	public String expand( MssCFGenContext genContext ) {
		throw new RuntimeException( "GiKbGelPopObj.expand() must be specialized by the pop implementation" );
	}
}
