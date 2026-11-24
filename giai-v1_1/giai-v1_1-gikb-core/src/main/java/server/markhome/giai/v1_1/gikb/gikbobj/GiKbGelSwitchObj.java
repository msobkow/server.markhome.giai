// Description: Java 25 base object instance implementation for GelSwitch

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
import com.github.msobkow.cfcore.MssCF.*;

public class GiKbGelSwitchObj
	extends GiKbGelInstructionObj
	implements IGiKbGelSwitchObj
{
	protected List<IGiKbGelSwitchLimbObj> optionalChildrenSwitchLimb;

	public GiKbGelSwitchObj() {
		super();
	}

	public GiKbGelSwitchObj( IGiKbSchemaObj argSchema ) {
		super( argSchema );
	}

	@Override
	public int getClassCode() {
		return( ((IGiKbSchemaObj)schema).getGelSwitchTableObj().getClassCode() );
	}

	@Override
	public String getGenDefName() {
		return( "GelSwitch" );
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
		IGiKbGelSwitchObj retobj = ((IGiKbSchemaObj)getSchema()).getGelSwitchTableObj().realiseGelSwitch(
			(IGiKbGelSwitchObj)this );
		return( (IGiKbGelInstructionObj)retobj );
	}

	@Override
	public void forget() {
		((IGiKbSchemaObj)getSchema()).getGelSwitchTableObj().reallyDeepDisposeGelSwitch( (IGiKbGelSwitchObj)this );
	}

	@Override
	public IGiKbGelInstructionObj read() {
		IGiKbGelSwitchObj retobj = ((IGiKbSchemaObj)getSchema()).getGelSwitchTableObj().readGelSwitchByPIdx( getPKey().getRequiredTenantId(),
			getPKey().getRequiredGelCacheId(),
			getPKey().getRequiredGelInstId(), false );
		return( (IGiKbGelInstructionObj)retobj );
	}

	@Override
	public IGiKbGelInstructionObj read( boolean forceRead ) {
		IGiKbGelSwitchObj retobj = ((IGiKbSchemaObj)getSchema()).getGelSwitchTableObj().readGelSwitchByPIdx( getPKey().getRequiredTenantId(),
			getPKey().getRequiredGelCacheId(),
			getPKey().getRequiredGelInstId(), forceRead );
		return( (IGiKbGelInstructionObj)retobj );
	}

	@Override
	public IGiKbGelSwitchTableObj getGelSwitchTable() {
		return( ((IGiKbSchemaObj)getSchema()).getGelSwitchTableObj() );
	}

	@Override
	public IGiKbGelInstruction getRec() {
		if( rec == null ) {
			if( isNew ) {
				rec = getSchema().getGiKbBackingStore().getGiKbFactory().getFactoryGelSwitch().newRec();
			}
			else {
				// Read the data rec via the backing store
				rec = getSchema().getGiKbBackingStore().getTableGelSwitch().readDerivedByPIdx( ((IGiKbSchemaObj)getSchema()).getAuthorization(),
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
		if( ! ( ( value == null ) || ! ( value instanceof IGiKbGelSwitch ) ) ) {
			throw new CFUnsupportedClassException( getClass(),
				"setRec",
				"value",
				value,
				"GiKbGelSwitchRec" );
		}
		rec = value;
		copyRecToPKey();
		requiredOwnerTenant = null;
		requiredContainerGelCache = null;
		optionalLookupChainInst = null;
	}

	@Override
	public IGiKbGelSwitch getGelSwitchRec() {
		return( (IGiKbGelSwitch)getRec() );
	}

	@Override
	public IGiKbGelInstructionEditObj beginEdit() {
		if( edit != null ) {
			throw new CFEditAlreadyOpenException( getClass(), "beginEdit" );
		}
		IGiKbGelSwitchObj lockobj;
		if( getIsNew() ) {
			lockobj = (IGiKbGelSwitchObj)this;
		}
		else {
			lockobj = ((IGiKbSchemaObj)getSchema()).getGelSwitchTableObj().lockGelSwitch( getPKey() );
		}
		edit = ((IGiKbSchemaObj)getSchema()).getGelSwitchTableObj().newEditInstance( lockobj );
		return( (IGiKbGelInstructionEditObj)edit );
	}

	@Override
	public IGiKbGelSwitchEditObj getEditAsGelSwitch() {
		return( (IGiKbGelSwitchEditObj)edit );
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
	public List<IGiKbGelSwitchLimbObj> getOptionalChildrenSwitchLimb() {
		List<IGiKbGelSwitchLimbObj> retval;
		retval = ((IGiKbSchemaObj)getSchema()).getGelSwitchLimbTableObj().readGelSwitchLimbBySwitchIdx( getPKey().getRequiredTenantId(),
			getPKey().getRequiredGelCacheId(),
			getPKey().getRequiredGelInstId(),
			false );
		return( retval );
	}

	@Override
	public List<IGiKbGelSwitchLimbObj> getOptionalChildrenSwitchLimb( boolean forceRead ) {
		List<IGiKbGelSwitchLimbObj> retval;
		retval = ((IGiKbSchemaObj)getSchema()).getGelSwitchLimbTableObj().readGelSwitchLimbBySwitchIdx( getPKey().getRequiredTenantId(),
			getPKey().getRequiredGelCacheId(),
			getPKey().getRequiredGelInstId(),
			forceRead );
		return( retval );
	}

	@Override
	public String getRequiredValueExpansion() {
		return( getGelSwitchRec().getRequiredValueExpansion() );
	}

	@Override
	public String getOptionalNilExpansion() {
		return( getGelSwitchRec().getOptionalNilExpansion() );
	}

	@Override
	public String getOptionalEmptyExpansion() {
		return( getGelSwitchRec().getOptionalEmptyExpansion() );
	}

	@Override
	public String getRequiredDefaultExpansion() {
		return( getGelSwitchRec().getRequiredDefaultExpansion() );
	}

	public String expand( MssCFGenContext genContext ) {
		final String S_ProcName = "GiKbGelSwitchObj.expand() ";

		String valueExpansion = getRequiredValueExpansion();
		if( ( valueExpansion == null ) || ( valueExpansion.length() == 0 ) ) {
			throw new RuntimeException( S_ProcName + "ValueExpansion was not properly set" );
		}

		IGiKbGenItemObj valueItem = genContext.getGenEngine().findContextItem(genContext, valueExpansion );
		if( valueItem == null ) {
			throw new RuntimeException( S_ProcName + "Could not resolve Value expansion \"" + valueExpansion + "\"" );
		}

		String valueStrValue;
		if( valueItem instanceof MssCFGenFileObj ) {
			valueStrValue = ((MssCFGenFileObj)valueItem).expandBody( genContext );
		}
		else if( valueItem instanceof MssCFGenRuleObj ) {
			valueStrValue = ((MssCFGenRuleObj)valueItem).expandBody( genContext );
		}
		else if (valueItem instanceof MssCFGenTruncObj) {
			valueStrValue = ((MssCFGenTruncObj)valueItem).expandBody( genContext );
		}
		else if (valueItem instanceof MssCFGenBindObj) {
			valueStrValue = ((MssCFGenBindObj)valueItem).expandBody( genContext );
		}
		else if( valueItem instanceof MssCFGenReferenceObj ) {
			throw new RuntimeException(S_ProcName + "Cannot expand reference " + valueItem.getRequiredName() + " directly");
		}
		else if( valueItem instanceof MssCFGenIteratorObj ) {
			valueStrValue = ((MssCFGenIteratorObj)valueItem).expandBody( genContext );
		}
		else {
			throw new RuntimeException( S_ProcName +  "Unsupported generation item class" );
		}

		//	If null was returned, invoke either the nil or default macro
		//	and return the result

		String retval;
		if( valueStrValue == null ) {

			String effectiveExpansion = getOptionalNilExpansion();
			if( ( effectiveExpansion == null ) || ( effectiveExpansion.length() == 0 ) ) {
				effectiveExpansion = getRequiredDefaultExpansion();
				if( ( effectiveExpansion == null ) || ( effectiveExpansion.length() == 0 ) ) {
					throw new RuntimeException( S_ProcName + "Neither NilExpansion nor DefaultExpansion were compiled properly" );
				}
			}

			IGiKbGenItemObj genItem = genContext.getGenEngine().findContextItem(genContext, effectiveExpansion );
			if( genItem == null ) {
				throw new RuntimeException( S_ProcName + "Could not resolve expansion \"" + effectiveExpansion + "\"" );
			}

			if( genItem instanceof MssCFGenFileObj ) {
				retval = ((MssCFGenFileObj)genItem).expandBody( genContext );
			}
			else if( genItem instanceof MssCFGenRuleObj ) {
				retval = ((MssCFGenRuleObj)genItem).expandBody( genContext );
			}
			else if (genItem instanceof MssCFGenTruncObj) {
				retval = ((MssCFGenTruncObj)genItem).expandBody( genContext );
			}
			else if (genItem instanceof MssCFGenBindObj) {
				retval = ((MssCFGenBindObj)genItem).expandBody( genContext );
			}
			else if( genItem instanceof MssCFGenReferenceObj ) {
				throw new RuntimeException(S_ProcName + "Cannot expand reference " + genItem.getRequiredName() + " directly");
			}
			else if( genItem instanceof MssCFGenIteratorObj ) {
				retval = ((MssCFGenIteratorObj)genItem).expandBody( genContext );
			}
			else {
				throw new RuntimeException( S_ProcName +  "Unsupported generation item class" );
			}
		}
		else if( valueStrValue.length() == 0 ) {

			String effectiveExpansion = getOptionalEmptyExpansion();
			if( ( effectiveExpansion == null ) || ( effectiveExpansion.length() == 0 ) ) {
				effectiveExpansion = getRequiredDefaultExpansion();
				if( ( effectiveExpansion == null ) || ( effectiveExpansion.length() == 0 ) ) {
					throw new RuntimeException( S_ProcName + "Neither EmptyExpansion nor DefaultExpansion were compiled properly" );
				}
			}

			IGiKbGenItemObj genItem = genContext.getGenEngine().findContextItem(genContext, effectiveExpansion );
			if( genItem == null ) {
				throw new RuntimeException( S_ProcName + "Could not resolve expansion \"" + effectiveExpansion + "\"" );
			}

			if( genItem instanceof MssCFGenFileObj ) {
				retval = ((MssCFGenFileObj)genItem).expandBody( genContext );
			}
			else if( genItem instanceof MssCFGenRuleObj ) {
				retval = ((MssCFGenRuleObj)genItem).expandBody( genContext );
			}
			else if (genItem instanceof MssCFGenTruncObj) {
				retval = ((MssCFGenTruncObj)genItem).expandBody( genContext );
			}
			else if (genItem instanceof MssCFGenBindObj) {
				retval = ((MssCFGenBindObj)genItem).expandBody( genContext );
			}
			else if( genItem instanceof MssCFGenReferenceObj ) {
				throw new RuntimeException(S_ProcName + "Cannot expand reference " + genItem.getRequiredName() + " directly");
			}
			else if( genItem instanceof MssCFGenIteratorObj ) {
				retval = ((MssCFGenIteratorObj)genItem).expandBody( genContext );
			}
			else {
				throw new RuntimeException( S_ProcName +  "Unsupported generation item class" );
			}
		}
		else {
			String effectiveExpansion;
			IGiKbGelSwitchLimbObj switchLimb = genContext.getGenEngine().getGelSwitchLimbTableObj().readGelSwitchLimbByPIdx( getRequiredTenantId(), getRequiredGelCacheId(), getRequiredGelInstId(), valueStrValue );
			if( switchLimb != null ) {
				effectiveExpansion = switchLimb.getRequiredLimbExpansion();
				if( ( effectiveExpansion == null ) || ( effectiveExpansion.length() == 0 ) ) {
					throw new RuntimeException( S_ProcName + "Switch limb for " + valueStrValue + " nas a null or empty LimbExpansion" );
				}
			}
			else {
				effectiveExpansion = getRequiredDefaultExpansion();
				if( ( effectiveExpansion == null ) || ( effectiveExpansion.length() == 0 ) ) {
					throw new RuntimeException( S_ProcName + "Switch nas a null or empty DefaultExpansion" );
				}
			}

			IGiKbGenItemObj genItem = genContext.getGenEngine().findContextItem(genContext, effectiveExpansion );
			if( genItem == null ) {
				throw new RuntimeException( S_ProcName + "Could not resolve expansion \"" + effectiveExpansion + "\"" );
			}

			if( genItem instanceof MssCFGenFileObj ) {
				retval = ((MssCFGenFileObj)genItem).expandBody( genContext );
			}
			else if( genItem instanceof MssCFGenRuleObj ) {
				retval = ((MssCFGenRuleObj)genItem).expandBody( genContext );
			}
			else if (genItem instanceof MssCFGenTruncObj) {
				retval = ((MssCFGenTruncObj)genItem).expandBody( genContext );
			}
			else if (genItem instanceof MssCFGenBindObj) {
				retval = ((MssCFGenBindObj)genItem).expandBody( genContext );
			}
			else if( genItem instanceof MssCFGenReferenceObj ) {
				throw new RuntimeException(S_ProcName + "Cannot expand reference " + genItem.getRequiredName() + " directly");
			}
			else if( genItem instanceof MssCFGenIteratorObj ) {
				retval = ((MssCFGenIteratorObj)genItem).expandBody( genContext );
			}
			else {
				throw new RuntimeException( S_ProcName +  "Unsupported generation item class" );
			}
		}

		if( retval == null ) {
			retval = "$" + getRequiredSourceText() + "$";
		}

		return( retval );
	}
}
