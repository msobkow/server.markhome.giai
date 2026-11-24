// Description: Java 25 base object instance implementation for GelInstruction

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

public class GiKbGelInstructionObj
	implements IGiKbGelInstructionObj
{
	protected boolean isNew;
	protected IGiKbGelInstructionEditObj edit;
	protected IGiKbSchemaObj schema;
	protected IGiKbGelInstructionPKey pKey;
	protected IGiKbGelInstruction rec;
	protected IGiKbTenantObj requiredOwnerTenant;
	protected IGiKbGelCacheObj requiredContainerGelCache;
	protected IGiKbGelInstructionObj optionalLookupChainInst;

	public GiKbGelInstructionObj() {
		isNew = true;
		requiredOwnerTenant = null;
		requiredContainerGelCache = null;
		optionalLookupChainInst = null;
	}

	public GiKbGelInstructionObj( IGiKbSchemaObj argSchema ) {
		schema = argSchema;
		isNew = true;
		edit = null;
		requiredOwnerTenant = null;
		requiredContainerGelCache = null;
		optionalLookupChainInst = null;
	}

	@Override
	public int getClassCode() {
		return( ((IGiKbSchemaObj)schema).getGelInstructionTableObj().getClassCode() );
	}

	@Override
	public String getGenDefName() {
		return( "GelInstruction" );
	}

	@Override
	public ICFAnyObj getObjScope() {
		IGiKbGelCacheObj scope = getRequiredContainerGelCache();
		return( scope );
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
	public IGiKbGelInstructionObj realise() {
		IGiKbGelInstructionObj retobj = ((IGiKbSchemaObj)getSchema()).getGelInstructionTableObj().realiseGelInstruction(
			(IGiKbGelInstructionObj)this );
		return( (IGiKbGelInstructionObj)retobj );
	}

	@Override
	public void forget() {
		((IGiKbSchemaObj)getSchema()).getGelInstructionTableObj().reallyDeepDisposeGelInstruction( (IGiKbGelInstructionObj)this );
	}

	@Override
	public IGiKbGelInstructionObj read() {
		IGiKbGelInstructionObj retobj = ((IGiKbSchemaObj)getSchema()).getGelInstructionTableObj().readGelInstructionByPIdx( getPKey().getRequiredTenantId(),
			getPKey().getRequiredGelCacheId(),
			getPKey().getRequiredGelInstId(), false );
		return( (IGiKbGelInstructionObj)retobj );
	}

	@Override
	public IGiKbGelInstructionObj read( boolean forceRead ) {
		IGiKbGelInstructionObj retobj = ((IGiKbSchemaObj)getSchema()).getGelInstructionTableObj().readGelInstructionByPIdx( getPKey().getRequiredTenantId(),
			getPKey().getRequiredGelCacheId(),
			getPKey().getRequiredGelInstId(), forceRead );
		return( (IGiKbGelInstructionObj)retobj );
	}

	@Override
	public IGiKbGelInstructionTableObj getGelInstructionTable() {
		return( ((IGiKbSchemaObj)getSchema()).getGelInstructionTableObj() );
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
	public IGiKbGelInstruction getRec() {
		if( rec == null ) {
			if( isNew ) {
				rec = getSchema().getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newRec();
			}
			else {
				// Read the data rec via the backing store
				rec = getSchema().getGiKbBackingStore().getTableGelInstruction().readDerivedByPIdx( ((IGiKbSchemaObj)getSchema()).getAuthorization(),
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
		if( ! ( ( value == null ) || ! ( value instanceof IGiKbGelInstruction ) ) ) {
			throw new CFUnsupportedClassException( getClass(),
				"setRec",
				"value",
				value,
				"GiKbGelInstructionRec" );
		}
		rec = value;
		copyRecToPKey();
		requiredOwnerTenant = null;
		requiredContainerGelCache = null;
		optionalLookupChainInst = null;
	}

	@Override
	public IGiKbGelInstruction getGelInstructionRec() {
		return( (IGiKbGelInstruction)getRec() );
	}

	@Override
	public IGiKbGelInstructionPKey getPKey() {
		if( pKey == null ) {
			pKey = getSchema().getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newPKey();
		}
		return( pKey );
	}

	@Override
	public void setPKey( IGiKbGelInstructionPKey value ) {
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
	public IGiKbGelInstructionEditObj beginEdit() {
		if( edit != null ) {
			throw new CFEditAlreadyOpenException( getClass(), "beginEdit" );
		}
		IGiKbGelInstructionObj lockobj;
		if( getIsNew() ) {
			lockobj = (IGiKbGelInstructionObj)this;
		}
		else {
			lockobj = ((IGiKbSchemaObj)getSchema()).getGelInstructionTableObj().lockGelInstruction( getPKey() );
		}
		edit = ((IGiKbSchemaObj)getSchema()).getGelInstructionTableObj().newEditInstance( lockobj );
		return( (IGiKbGelInstructionEditObj)edit );
	}

	@Override
	public void endEdit() {
		edit = null;
	}

	@Override
	public IGiKbGelInstructionEditObj getEdit() {
		return( edit );
	}

	@Override
	public IGiKbGelInstructionEditObj getEditAsGelInstruction() {
		return( (IGiKbGelInstructionEditObj)edit );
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
	public IGiKbTenantObj getRequiredOwnerTenant() {
		return( getRequiredOwnerTenant( false ) );
	}

	@Override
	public IGiKbTenantObj getRequiredOwnerTenant( boolean forceRead ) {
		if( ( requiredOwnerTenant == null ) || forceRead ) {
			boolean anyMissing = false;
			if( ! anyMissing ) {
				requiredOwnerTenant = ((IGiKbSchemaObj)getSchema()).getTenantTableObj().readTenantByIdIdx( getPKey().getRequiredTenantId(), forceRead );
			}
		}
		return( requiredOwnerTenant );
	}

	@Override
	public IGiKbGelCacheObj getRequiredContainerGelCache() {
		return( getRequiredContainerGelCache( false ) );
	}

	@Override
	public IGiKbGelCacheObj getRequiredContainerGelCache( boolean forceRead ) {
		if( ( requiredContainerGelCache == null ) || forceRead ) {
			boolean anyMissing = false;
			if( ! anyMissing ) {
				requiredContainerGelCache = ((IGiKbSchemaObj)getSchema()).getGelCacheTableObj().readGelCacheByIdIdx( getPKey().getRequiredTenantId(),
					getPKey().getRequiredGelCacheId(), forceRead );
			}
		}
		return( requiredContainerGelCache );
	}

	@Override
	public IGiKbGelInstructionObj getOptionalLookupChainInst() {
		return( getOptionalLookupChainInst( false ) );
	}

	@Override
	public IGiKbGelInstructionObj getOptionalLookupChainInst( boolean forceRead ) {
		if( ( optionalLookupChainInst == null ) || forceRead ) {
			boolean anyMissing = false;
			if( getGelInstructionRec().getOptionalChainInstTenantId() == null ) {
				anyMissing = true;
			}
			if( getGelInstructionRec().getOptionalChainInstGelCacheId() == null ) {
				anyMissing = true;
			}
			if( getGelInstructionRec().getOptionalChainInstGelInstId() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				optionalLookupChainInst = ((IGiKbSchemaObj)getSchema()).getGelInstructionTableObj().readGelInstructionByPIdx( getGelInstructionRec().getOptionalChainInstTenantId(),
					getGelInstructionRec().getOptionalChainInstGelCacheId(),
					getGelInstructionRec().getOptionalChainInstGelInstId(), forceRead );
			}
		}
		return( optionalLookupChainInst );
	}

	@Override
	public Long getOptionalChainInstTenantId() {
		return( getGelInstructionRec().getOptionalChainInstTenantId() );
	}

	@Override
	public Long getOptionalChainInstGelCacheId() {
		return( getGelInstructionRec().getOptionalChainInstGelCacheId() );
	}

	@Override
	public Long getOptionalChainInstGelInstId() {
		return( getGelInstructionRec().getOptionalChainInstGelInstId() );
	}

	@Override
	public String getRequiredSourceText() {
		return( getGelInstructionRec().getRequiredSourceText() );
	}

	@Override
	public void copyPKeyToRec() {
		if( rec != null ) {
			rec.getPKey().setRequiredTenantId(getPKey().getRequiredTenantId());
			rec.getPKey().setRequiredGelCacheId(getPKey().getRequiredGelCacheId());
			rec.getPKey().setRequiredGelInstId(getPKey().getRequiredGelInstId());
		}
		if( edit != null ) {
			edit.copyPKeyToRec();
		}
	}

	@Override
	public void copyRecToPKey() {
		if( rec != null ) {
			getPKey().setRequiredTenantId(rec.getPKey().getRequiredTenantId());
			getPKey().setRequiredGelCacheId(rec.getPKey().getRequiredGelCacheId());
			getPKey().setRequiredGelInstId(rec.getPKey().getRequiredGelInstId());
		}
	}

	public void linkChainInstruction( IGiKbGelInstructionObj calledInstruction ) {
		final String S_ProcName = "linkChainInstruction";
		final String S_ChainInstAlreadySet = "ChainInst lookup already set for instruction ";
		if( null != getOptionalLookupChainInst() ) {
			throw new CFLibUsageException( getClass(), S_ProcName, S_ChainInstAlreadySet + getPKey().toString() );
		}
		IGiKbGelInstructionEditObj editSelf = (IGiKbGelInstructionEditObj)beginEdit();
		editSelf.setOptionalLookupChainInst( calledInstruction );
		editSelf.update();
		editSelf = null;
	}

	public void addCalledInstruction( IGiKbGelCacheObj gelCache, IGiKbGelInstructionObj calledInstruction ) {
		final String S_ProcName = "addCalledInstruction";
		final String S_ChainInstAlreadySet = "ChainInst lookup already set for instruction ";
		if( null != getOptionalLookupChainInst() ) {
			throw new CFLibUsageException( getClass(), S_ProcName, S_ChainInstAlreadySet + getPKey().toString() );
		}
		IGiKbGelInstructionEditObj editSelf = (IGiKbGelInstructionEditObj)beginEdit();
		editSelf.setOptionalLookupChainInst( calledInstruction );
		editSelf.update();
		editSelf = null;
	}

	public String expand( MssCFGenContext genContext ) {
		throw new RuntimeException( "GiKbGelInstructionObj.expand() Must be overloaded by specializing instruction implementation" );
	}
}
