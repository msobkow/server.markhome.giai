// Description: Java 25 base object instance implementation for GenRule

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
import com.github.msobkow.cfcore.MssCF.MssCFGelCompiler;
import com.github.msobkow.cfcore.MssCF.MssCFGenContext;

public class GiKbGenRuleObj
	extends GiKbGenItemObj
	implements IGiKbGenRuleObj
{
	protected IGiKbGelExecutableObj optionalComponentsBodyGel;

	public GiKbGenRuleObj() {
		super();
	}

	public GiKbGenRuleObj( IGiKbSchemaObj argSchema ) {
		super( argSchema );
	}

	@Override
	public int getClassCode() {
		return( ((IGiKbSchemaObj)schema).getGenRuleTableObj().getClassCode() );
	}

	@Override
	public String getGenDefName() {
		return( "GenRule" );
	}

	@Override
	public ICFAnyObj getObjScope() {
		return( super.getObjScope() );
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
	public IGiKbGenItemObj realise() {
		IGiKbGenRuleObj retobj = ((IGiKbSchemaObj)getSchema()).getGenRuleTableObj().realiseGenRule(
			(IGiKbGenRuleObj)this );
		return( (IGiKbGenItemObj)retobj );
	}

	@Override
	public void forget() {
		((IGiKbSchemaObj)getSchema()).getGenRuleTableObj().reallyDeepDisposeGenRule( (IGiKbGenRuleObj)this );
	}

	@Override
	public IGiKbGenItemObj read() {
		IGiKbGenRuleObj retobj = ((IGiKbSchemaObj)getSchema()).getGenRuleTableObj().readGenRuleByItemIdIdx( getPKey().getRequiredTenantId(),
			getPKey().getRequiredCartridgeId(),
			getPKey().getRequiredItemId(), false );
		return( (IGiKbGenItemObj)retobj );
	}

	@Override
	public IGiKbGenItemObj read( boolean forceRead ) {
		IGiKbGenRuleObj retobj = ((IGiKbSchemaObj)getSchema()).getGenRuleTableObj().readGenRuleByItemIdIdx( getPKey().getRequiredTenantId(),
			getPKey().getRequiredCartridgeId(),
			getPKey().getRequiredItemId(), forceRead );
		return( (IGiKbGenItemObj)retobj );
	}

	@Override
	public IGiKbGenRuleTableObj getGenRuleTable() {
		return( ((IGiKbSchemaObj)getSchema()).getGenRuleTableObj() );
	}

	@Override
	public IGiKbGenItem getRec() {
		if( rec == null ) {
			if( isNew ) {
				rec = getSchema().getGiKbBackingStore().getGiKbFactory().getFactoryGenRule().newRec();
			}
			else {
				// Read the data rec via the backing store
				rec = getSchema().getGiKbBackingStore().getTableGenRule().readDerivedByItemIdIdx( ((IGiKbSchemaObj)getSchema()).getAuthorization(),
						getPKey().getRequiredTenantId(),
						getPKey().getRequiredCartridgeId(),
						getPKey().getRequiredItemId() );
				if( rec != null ) {
					copyRecToPKey();
				}
			}
		}
		return( rec );
	}

	@Override
	public void setRec( IGiKbGenItem value ) {
		if( ! ( ( value == null ) || ! ( value instanceof IGiKbGenRule ) ) ) {
			throw new CFUnsupportedClassException( getClass(),
				"setRec",
				"value",
				value,
				"GiKbGenRuleRec" );
		}
		rec = value;
		copyRecToPKey();
		requiredOwnerTenant = null;
		requiredContainerCartridge = null;
		requiredLookupRuleType = null;
		requiredLookupToolSet = null;
		optionalLookupScopeDef = null;
		requiredLookupGenDef = null;
		optionalLookupProbe = null;
	}

	@Override
	public IGiKbGenRule getGenRuleRec() {
		return( (IGiKbGenRule)getRec() );
	}

	@Override
	public IGiKbGenItemEditObj beginEdit() {
		if( edit != null ) {
			throw new CFEditAlreadyOpenException( getClass(), "beginEdit" );
		}
		IGiKbGenRuleObj lockobj;
		if( getIsNew() ) {
			lockobj = (IGiKbGenRuleObj)this;
		}
		else {
			lockobj = ((IGiKbSchemaObj)getSchema()).getGenRuleTableObj().lockGenRule( getPKey() );
		}
		edit = ((IGiKbSchemaObj)getSchema()).getGenRuleTableObj().newEditInstance( lockobj );
		return( (IGiKbGenItemEditObj)edit );
	}

	@Override
	public IGiKbGenRuleEditObj getEditAsGenRule() {
		return( (IGiKbGenRuleEditObj)edit );
	}

	@Override
	public long getRequiredTenantId() {
		return( getPKey().getRequiredTenantId() );
	}

	@Override
	public long getRequiredCartridgeId() {
		return( getPKey().getRequiredCartridgeId() );
	}

	@Override
	public long getRequiredItemId() {
		return( getPKey().getRequiredItemId() );
	}

	@Override
	public IGiKbGelExecutableObj getOptionalComponentsBodyGel() {
		return( getOptionalComponentsBodyGel( false ) );
	}

	@Override
	public IGiKbGelExecutableObj getOptionalComponentsBodyGel( boolean forceRead ) {
		if( ( optionalComponentsBodyGel == null ) || forceRead ) {
			boolean anyMissing = false;
			if( getGenRuleRec().getOptionalBodyTenantId() == null ) {
				anyMissing = true;
			}
			if( getGenRuleRec().getOptionalBodyGelCacheId() == null ) {
				anyMissing = true;
			}
			if( getGenRuleRec().getOptionalBodyGelId() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				optionalComponentsBodyGel = ((IGiKbSchemaObj)getSchema()).getGelExecutableTableObj().readGelExecutableByPIdx( getGenRuleRec().getOptionalBodyTenantId(),
					getGenRuleRec().getOptionalBodyGelCacheId(),
					getGenRuleRec().getOptionalBodyGelId(), forceRead );
			}
		}
		return( optionalComponentsBodyGel );
	}

	@Override
	public String getRequiredDefinedNear() {
		return( getGenRuleRec().getRequiredDefinedNear() );
	}

	@Override
	public String getRequiredBody() {
		return( getGenRuleRec().getRequiredBody() );
	}

	@Override
	public Long getOptionalBodyTenantId() {
		return( getGenRuleRec().getOptionalBodyTenantId() );
	}

	@Override
	public Long getOptionalBodyGelCacheId() {
		return( getGenRuleRec().getOptionalBodyGelCacheId() );
	}

	@Override
	public Long getOptionalBodyGelId() {
		return( getGenRuleRec().getOptionalBodyGelId() );
	}

	public static IGiKbGelExecutableObj getBodyBin( MssCFGelCompiler gelCompiler, IGiKbGenRuleObj genRule ) {
		final String S_ProcName = "GiKbGenRuleObj.getBodyBin() ";
		IGiKbGelExecutableObj bin = genRule.getOptionalComponentsBodyGel();
		if( bin == null ) {
			String execName = genRule.getRequiredLookupToolSet().getRequiredName()
				+ "::" + genRule.getRequiredLookupRuleType().getRequiredName()
				+ "::" + (( genRule.getOptionalLookupScopeDef() == null ) ? "Object" : genRule.getOptionalLookupScopeDef().getRequiredName() )
				+ "::" + genRule.getRequiredLookupGenDef().getRequiredName()
				+ "::" + genRule.getRequiredName()
				+ "::Body";
			String source = genRule.getRequiredBody();
			bin = gelCompiler.compileExecutable( execName, source );
			if( bin == null ) {
				throw new RuntimeException( S_ProcName + "Could not compile Body GEL executable from source \"" + source + "\"" );
			}

			IGiKbGenRuleEditObj editRule = genRule.getEditAsGenRule();
			if( editRule != null ) {
				editRule.setOptionalComponentsBodyGel( bin );
			}
			else {
				editRule = (IGiKbGenRuleEditObj)genRule.beginEdit();
				editRule.setOptionalComponentsBodyGel( bin );
				editRule.update();
				editRule = null;
			}
		}
		return( bin );
	}
}
