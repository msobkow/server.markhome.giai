// Description: Java 25 base object instance implementation for GelConstrain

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

public class GiKbGelConstrainObj
	extends GiKbGelInstructionObj
	implements IGiKbGelConstrainObj
{
	protected IGiKbGelInstructionObj optionalLookupRemainder;

	public GiKbGelConstrainObj() {
		super();
		optionalLookupRemainder = null;
	}

	public GiKbGelConstrainObj( IGiKbSchemaObj argSchema ) {
		super( argSchema );
		optionalLookupRemainder = null;
	}

	@Override
	public int getClassCode() {
		return( ((IGiKbSchemaObj)schema).getGelConstrainTableObj().getClassCode() );
	}

	@Override
	public String getGenDefName() {
		return( "GelConstrain" );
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
		IGiKbGelConstrainObj retobj = ((IGiKbSchemaObj)getSchema()).getGelConstrainTableObj().realiseGelConstrain(
			(IGiKbGelConstrainObj)this );
		return( (IGiKbGelInstructionObj)retobj );
	}

	@Override
	public void forget() {
		((IGiKbSchemaObj)getSchema()).getGelConstrainTableObj().reallyDeepDisposeGelConstrain( (IGiKbGelConstrainObj)this );
	}

	@Override
	public IGiKbGelInstructionObj read() {
		IGiKbGelConstrainObj retobj = ((IGiKbSchemaObj)getSchema()).getGelConstrainTableObj().readGelConstrainByPIdx( getPKey().getRequiredTenantId(),
			getPKey().getRequiredGelCacheId(),
			getPKey().getRequiredGelInstId(), false );
		return( (IGiKbGelInstructionObj)retobj );
	}

	@Override
	public IGiKbGelInstructionObj read( boolean forceRead ) {
		IGiKbGelConstrainObj retobj = ((IGiKbSchemaObj)getSchema()).getGelConstrainTableObj().readGelConstrainByPIdx( getPKey().getRequiredTenantId(),
			getPKey().getRequiredGelCacheId(),
			getPKey().getRequiredGelInstId(), forceRead );
		return( (IGiKbGelInstructionObj)retobj );
	}

	@Override
	public IGiKbGelConstrainTableObj getGelConstrainTable() {
		return( ((IGiKbSchemaObj)getSchema()).getGelConstrainTableObj() );
	}

	@Override
	public IGiKbGelInstruction getRec() {
		if( rec == null ) {
			if( isNew ) {
				rec = getSchema().getGiKbBackingStore().getGiKbFactory().getFactoryGelConstrain().newRec();
			}
			else {
				// Read the data rec via the backing store
				rec = getSchema().getGiKbBackingStore().getTableGelConstrain().readDerivedByPIdx( ((IGiKbSchemaObj)getSchema()).getAuthorization(),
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
		if( ! ( ( value == null ) || ! ( value instanceof IGiKbGelConstrain ) ) ) {
			throw new CFUnsupportedClassException( getClass(),
				"setRec",
				"value",
				value,
				"GiKbGelConstrainRec" );
		}
		rec = value;
		copyRecToPKey();
		requiredOwnerTenant = null;
		requiredContainerGelCache = null;
		optionalLookupChainInst = null;
		optionalLookupRemainder = null;
	}

	@Override
	public IGiKbGelConstrain getGelConstrainRec() {
		return( (IGiKbGelConstrain)getRec() );
	}

	@Override
	public IGiKbGelInstructionEditObj beginEdit() {
		if( edit != null ) {
			throw new CFEditAlreadyOpenException( getClass(), "beginEdit" );
		}
		IGiKbGelConstrainObj lockobj;
		if( getIsNew() ) {
			lockobj = (IGiKbGelConstrainObj)this;
		}
		else {
			lockobj = ((IGiKbSchemaObj)getSchema()).getGelConstrainTableObj().lockGelConstrain( getPKey() );
		}
		edit = ((IGiKbSchemaObj)getSchema()).getGelConstrainTableObj().newEditInstance( lockobj );
		return( (IGiKbGelInstructionEditObj)edit );
	}

	@Override
	public IGiKbGelConstrainEditObj getEditAsGelConstrain() {
		return( (IGiKbGelConstrainEditObj)edit );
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
			if( getGelConstrainRec().getOptionalRemainderTenantId() == null ) {
				anyMissing = true;
			}
			if( getGelConstrainRec().getOptionalRemainderInstId() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				optionalLookupRemainder = ((IGiKbSchemaObj)getSchema()).getGelInstructionTableObj().readGelInstructionByPIdx( getGelConstrainRec().getOptionalRemainderTenantId(),
					getGelConstrainRec().getRequiredRemainderGelCacheId(),
					getGelConstrainRec().getOptionalRemainderInstId(), forceRead );
			}
		}
		return( optionalLookupRemainder );
	}

	@Override
	public Long getOptionalHardConstraint() {
		return( getGelConstrainRec().getOptionalHardConstraint() );
	}

	@Override
	public String getOptionalConstrainingName() {
		return( getGelConstrainRec().getOptionalConstrainingName() );
	}

	@Override
	public Long getOptionalRemainderTenantId() {
		return( getGelConstrainRec().getOptionalRemainderTenantId() );
	}

	@Override
	public long getRequiredRemainderGelCacheId() {
		return( getGelConstrainRec().getRequiredRemainderGelCacheId() );
	}

	@Override
	public Long getOptionalRemainderInstId() {
		return( getGelConstrainRec().getOptionalRemainderInstId() );
	}

	public String expand( MssCFGenContext genContext ) {
		throw new RuntimeException( "GiKbGelConstrainObj.expand() Implemention must be overriden by constraint specialization");
	}
}
