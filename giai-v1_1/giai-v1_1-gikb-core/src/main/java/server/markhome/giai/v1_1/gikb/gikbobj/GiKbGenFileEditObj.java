// Description: Java 25 edit object instance implementation for GiKb GenFile.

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

public class GiKbGenFileEditObj
	extends GiKbGenRuleEditObj

	implements IGiKbGenFileEditObj
{
	protected IGiKbGelExecutableObj optionalComponentsSrcBundleGel;
	protected IGiKbGelExecutableObj optionalComponentsBasePackageGel;
	protected IGiKbGelExecutableObj optionalComponentsModuleNameGel;
	protected IGiKbGelExecutableObj optionalComponentsSubPackageGel;
	protected IGiKbGelExecutableObj optionalComponentsExpClassGel;
	protected IGiKbGelExecutableObj optionalComponentsExpKeyNameGel;
	protected IGiKbGelExecutableObj optionalComponentsExpFileNameGel;

	public GiKbGenFileEditObj( IGiKbGenFileObj argOrig ) {
		super( argOrig );
	}

	@Override
	public int getClassCode() {
		return( ((IGiKbSchemaObj)orig.getSchema()).getGenFileTableObj().getClassCode() );
	}

	@Override
	public String getGenDefName() {
		return( "GenFile" );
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
		// We realise this so that it's record will get copied to orig during realization
		IGiKbGenFileObj retobj = getSchema().getGenFileTableObj().realiseGenFile( (IGiKbGenFileObj)this );
		return( retobj );
	}

	@Override
	public void forget() {
		getOrigAsGenFile().forget();
	}

	@Override
	public IGiKbGenItemObj create() {
		copyRecToOrig();
		IGiKbGenFileObj retobj = ((IGiKbSchemaObj)getOrigAsGenFile().getSchema()).getGenFileTableObj().createGenFile( getOrigAsGenFile() );
		if( retobj == getOrigAsGenFile() ) {
			copyOrigToRec();
		}
		return( retobj );
	}

	@Override
	public GiKbGenItemEditObj update() {
		getSchema().getGenFileTableObj().updateGenFile( (IGiKbGenFileObj)this );
		return( null );
	}

	@Override
	public GiKbGenItemEditObj deleteInstance() {
		if( getIsNew() ) {
			throw new CFCannotDeleteNewInstanceException( getClass(), "delete" );
		}
		getSchema().getGenFileTableObj().deleteGenFile( getOrigAsGenFile() );
		return( null );
	}

	@Override
	public IGiKbGenFileTableObj getGenFileTable() {
		return( orig.getSchema().getGenFileTableObj() );
	}

	@Override
	public IGiKbGenFileEditObj getEditAsGenFile() {
		return( (IGiKbGenFileEditObj)this );
	}

	@Override
	public IGiKbGenFileObj getOrigAsGenFile() {
		return( (IGiKbGenFileObj)orig );
	}

	@Override
	public IGiKbGenItem getRec() {
		if( rec == null ) {
			rec = getOrigAsGenFile().getSchema().getGiKbBackingStore().getGiKbFactory().getFactoryGenFile().newRec();
			rec.set( orig.getRec() );
		}
		return( rec );
	}

	@Override
	public void setRec( IGiKbGenItem value ) {
		if( rec != value ) {
			super.setRec( value );
		}
	}

	@Override
	public IGiKbGenFile getGenFileRec() {
		return( (IGiKbGenFile)getRec() );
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
	public void setRequiredItemId(long value) {
		if ((getPKey().getRequiredItemId() != value ) || ( getGenItemRec().getRequiredItemId() != value )) {
			getPKey().setRequiredItemId(value);
			getGenItemRec().setRequiredItemId( value );
		}
	}

	@Override
	public String getOptionalGenerateOnce() {
		return( getGenFileRec().getOptionalGenerateOnce() );
	}

	@Override
	public void setOptionalGenerateOnce( String value ) {
		if( getGenFileRec().getOptionalGenerateOnce() != value ) {
			getGenFileRec().setOptionalGenerateOnce( value );
		}
	}

	@Override
	public String getOptionalSourceBundle() {
		return( getGenFileRec().getOptionalSourceBundle() );
	}

	@Override
	public void setOptionalSourceBundle( String value ) {
		if( getGenFileRec().getOptionalSourceBundle() != value ) {
			getGenFileRec().setOptionalSourceBundle( value );
		}
	}

	@Override
	public Long getOptionalSourceBundleTenantId() {
		return( getGenFileRec().getOptionalSourceBundleTenantId() );
	}

	@Override
	public void setOptionalSourceBundleTenantId( Long value ) {
		if( getGenFileRec().getOptionalSourceBundleTenantId() != value ) {
			getGenFileRec().setOptionalSourceBundleTenantId( value );
			optionalComponentsSrcBundleGel = null;
			optionalComponentsBasePackageGel = null;
			optionalComponentsModuleNameGel = null;
			optionalComponentsSubPackageGel = null;
			optionalComponentsExpClassGel = null;
			optionalComponentsExpKeyNameGel = null;
			optionalComponentsExpFileNameGel = null;
		}
	}

	@Override
	public Long getOptionalSourceBundleGelCacheId() {
		return( getGenFileRec().getOptionalSourceBundleGelCacheId() );
	}

	@Override
	public void setOptionalSourceBundleGelCacheId( Long value ) {
		if( getGenFileRec().getOptionalSourceBundleGelCacheId() != value ) {
			getGenFileRec().setOptionalSourceBundleGelCacheId( value );
			optionalComponentsSrcBundleGel = null;
			optionalComponentsBasePackageGel = null;
			optionalComponentsModuleNameGel = null;
			optionalComponentsSubPackageGel = null;
			optionalComponentsExpClassGel = null;
			optionalComponentsExpKeyNameGel = null;
			optionalComponentsExpFileNameGel = null;
		}
	}

	@Override
	public Long getOptionalSourceBundleGelId() {
		return( getGenFileRec().getOptionalSourceBundleGelId() );
	}

	@Override
	public void setOptionalSourceBundleGelId( Long value ) {
		if( getGenFileRec().getOptionalSourceBundleGelId() != value ) {
			getGenFileRec().setOptionalSourceBundleGelId( value );
			optionalComponentsSrcBundleGel = null;
			optionalComponentsBasePackageGel = null;
			optionalComponentsModuleNameGel = null;
			optionalComponentsSubPackageGel = null;
			optionalComponentsExpClassGel = null;
			optionalComponentsExpKeyNameGel = null;
			optionalComponentsExpFileNameGel = null;
		}
	}

	@Override
	public String getOptionalModuleName() {
		return( getGenFileRec().getOptionalModuleName() );
	}

	@Override
	public void setOptionalModuleName( String value ) {
		if( getGenFileRec().getOptionalModuleName() != value ) {
			getGenFileRec().setOptionalModuleName( value );
		}
	}

	@Override
	public Long getOptionalModuleNameTenantId() {
		return( getGenFileRec().getOptionalModuleNameTenantId() );
	}

	@Override
	public void setOptionalModuleNameTenantId( Long value ) {
		if( getGenFileRec().getOptionalModuleNameTenantId() != value ) {
			getGenFileRec().setOptionalModuleNameTenantId( value );
			optionalComponentsSrcBundleGel = null;
			optionalComponentsBasePackageGel = null;
			optionalComponentsModuleNameGel = null;
			optionalComponentsSubPackageGel = null;
			optionalComponentsExpClassGel = null;
			optionalComponentsExpKeyNameGel = null;
			optionalComponentsExpFileNameGel = null;
		}
	}

	@Override
	public Long getOptionalModuleNameGelCacheId() {
		return( getGenFileRec().getOptionalModuleNameGelCacheId() );
	}

	@Override
	public void setOptionalModuleNameGelCacheId( Long value ) {
		if( getGenFileRec().getOptionalModuleNameGelCacheId() != value ) {
			getGenFileRec().setOptionalModuleNameGelCacheId( value );
			optionalComponentsSrcBundleGel = null;
			optionalComponentsBasePackageGel = null;
			optionalComponentsModuleNameGel = null;
			optionalComponentsSubPackageGel = null;
			optionalComponentsExpClassGel = null;
			optionalComponentsExpKeyNameGel = null;
			optionalComponentsExpFileNameGel = null;
		}
	}

	@Override
	public Long getOptionalModuleNameGelId() {
		return( getGenFileRec().getOptionalModuleNameGelId() );
	}

	@Override
	public void setOptionalModuleNameGelId( Long value ) {
		if( getGenFileRec().getOptionalModuleNameGelId() != value ) {
			getGenFileRec().setOptionalModuleNameGelId( value );
			optionalComponentsSrcBundleGel = null;
			optionalComponentsBasePackageGel = null;
			optionalComponentsModuleNameGel = null;
			optionalComponentsSubPackageGel = null;
			optionalComponentsExpClassGel = null;
			optionalComponentsExpKeyNameGel = null;
			optionalComponentsExpFileNameGel = null;
		}
	}

	@Override
	public String getOptionalBasePackageName() {
		return( getGenFileRec().getOptionalBasePackageName() );
	}

	@Override
	public void setOptionalBasePackageName( String value ) {
		if( getGenFileRec().getOptionalBasePackageName() != value ) {
			getGenFileRec().setOptionalBasePackageName( value );
		}
	}

	@Override
	public Long getOptionalBasePackageTenantId() {
		return( getGenFileRec().getOptionalBasePackageTenantId() );
	}

	@Override
	public void setOptionalBasePackageTenantId( Long value ) {
		if( getGenFileRec().getOptionalBasePackageTenantId() != value ) {
			getGenFileRec().setOptionalBasePackageTenantId( value );
			optionalComponentsSrcBundleGel = null;
			optionalComponentsBasePackageGel = null;
			optionalComponentsModuleNameGel = null;
			optionalComponentsSubPackageGel = null;
			optionalComponentsExpClassGel = null;
			optionalComponentsExpKeyNameGel = null;
			optionalComponentsExpFileNameGel = null;
		}
	}

	@Override
	public Long getOptionalBasePackageGelCacheId() {
		return( getGenFileRec().getOptionalBasePackageGelCacheId() );
	}

	@Override
	public void setOptionalBasePackageGelCacheId( Long value ) {
		if( getGenFileRec().getOptionalBasePackageGelCacheId() != value ) {
			getGenFileRec().setOptionalBasePackageGelCacheId( value );
			optionalComponentsSrcBundleGel = null;
			optionalComponentsBasePackageGel = null;
			optionalComponentsModuleNameGel = null;
			optionalComponentsSubPackageGel = null;
			optionalComponentsExpClassGel = null;
			optionalComponentsExpKeyNameGel = null;
			optionalComponentsExpFileNameGel = null;
		}
	}

	@Override
	public Long getOptionalBasePackageGelId() {
		return( getGenFileRec().getOptionalBasePackageGelId() );
	}

	@Override
	public void setOptionalBasePackageGelId( Long value ) {
		if( getGenFileRec().getOptionalBasePackageGelId() != value ) {
			getGenFileRec().setOptionalBasePackageGelId( value );
			optionalComponentsSrcBundleGel = null;
			optionalComponentsBasePackageGel = null;
			optionalComponentsModuleNameGel = null;
			optionalComponentsSubPackageGel = null;
			optionalComponentsExpClassGel = null;
			optionalComponentsExpKeyNameGel = null;
			optionalComponentsExpFileNameGel = null;
		}
	}

	@Override
	public String getOptionalSubPackageName() {
		return( getGenFileRec().getOptionalSubPackageName() );
	}

	@Override
	public void setOptionalSubPackageName( String value ) {
		if( getGenFileRec().getOptionalSubPackageName() != value ) {
			getGenFileRec().setOptionalSubPackageName( value );
		}
	}

	@Override
	public Long getOptionalSubPackageTenantId() {
		return( getGenFileRec().getOptionalSubPackageTenantId() );
	}

	@Override
	public void setOptionalSubPackageTenantId( Long value ) {
		if( getGenFileRec().getOptionalSubPackageTenantId() != value ) {
			getGenFileRec().setOptionalSubPackageTenantId( value );
			optionalComponentsSrcBundleGel = null;
			optionalComponentsBasePackageGel = null;
			optionalComponentsModuleNameGel = null;
			optionalComponentsSubPackageGel = null;
			optionalComponentsExpClassGel = null;
			optionalComponentsExpKeyNameGel = null;
			optionalComponentsExpFileNameGel = null;
		}
	}

	@Override
	public Long getOptionalSubPackageGelCacheId() {
		return( getGenFileRec().getOptionalSubPackageGelCacheId() );
	}

	@Override
	public void setOptionalSubPackageGelCacheId( Long value ) {
		if( getGenFileRec().getOptionalSubPackageGelCacheId() != value ) {
			getGenFileRec().setOptionalSubPackageGelCacheId( value );
			optionalComponentsSrcBundleGel = null;
			optionalComponentsBasePackageGel = null;
			optionalComponentsModuleNameGel = null;
			optionalComponentsSubPackageGel = null;
			optionalComponentsExpClassGel = null;
			optionalComponentsExpKeyNameGel = null;
			optionalComponentsExpFileNameGel = null;
		}
	}

	@Override
	public Long getOptionalSubPackageGelId() {
		return( getGenFileRec().getOptionalSubPackageGelId() );
	}

	@Override
	public void setOptionalSubPackageGelId( Long value ) {
		if( getGenFileRec().getOptionalSubPackageGelId() != value ) {
			getGenFileRec().setOptionalSubPackageGelId( value );
			optionalComponentsSrcBundleGel = null;
			optionalComponentsBasePackageGel = null;
			optionalComponentsModuleNameGel = null;
			optionalComponentsSubPackageGel = null;
			optionalComponentsExpClassGel = null;
			optionalComponentsExpKeyNameGel = null;
			optionalComponentsExpFileNameGel = null;
		}
	}

	@Override
	public String getOptionalExpansionClassName() {
		return( getGenFileRec().getOptionalExpansionClassName() );
	}

	@Override
	public void setOptionalExpansionClassName( String value ) {
		if( getGenFileRec().getOptionalExpansionClassName() != value ) {
			getGenFileRec().setOptionalExpansionClassName( value );
		}
	}

	@Override
	public Long getOptionalExpansionClassNameTenantId() {
		return( getGenFileRec().getOptionalExpansionClassNameTenantId() );
	}

	@Override
	public void setOptionalExpansionClassNameTenantId( Long value ) {
		if( getGenFileRec().getOptionalExpansionClassNameTenantId() != value ) {
			getGenFileRec().setOptionalExpansionClassNameTenantId( value );
			optionalComponentsSrcBundleGel = null;
			optionalComponentsBasePackageGel = null;
			optionalComponentsModuleNameGel = null;
			optionalComponentsSubPackageGel = null;
			optionalComponentsExpClassGel = null;
			optionalComponentsExpKeyNameGel = null;
			optionalComponentsExpFileNameGel = null;
		}
	}

	@Override
	public Long getOptionalExpansionClassNameGelCacheId() {
		return( getGenFileRec().getOptionalExpansionClassNameGelCacheId() );
	}

	@Override
	public void setOptionalExpansionClassNameGelCacheId( Long value ) {
		if( getGenFileRec().getOptionalExpansionClassNameGelCacheId() != value ) {
			getGenFileRec().setOptionalExpansionClassNameGelCacheId( value );
			optionalComponentsSrcBundleGel = null;
			optionalComponentsBasePackageGel = null;
			optionalComponentsModuleNameGel = null;
			optionalComponentsSubPackageGel = null;
			optionalComponentsExpClassGel = null;
			optionalComponentsExpKeyNameGel = null;
			optionalComponentsExpFileNameGel = null;
		}
	}

	@Override
	public Long getOptionalExpansionClassNameGelId() {
		return( getGenFileRec().getOptionalExpansionClassNameGelId() );
	}

	@Override
	public void setOptionalExpansionClassNameGelId( Long value ) {
		if( getGenFileRec().getOptionalExpansionClassNameGelId() != value ) {
			getGenFileRec().setOptionalExpansionClassNameGelId( value );
			optionalComponentsSrcBundleGel = null;
			optionalComponentsBasePackageGel = null;
			optionalComponentsModuleNameGel = null;
			optionalComponentsSubPackageGel = null;
			optionalComponentsExpClassGel = null;
			optionalComponentsExpKeyNameGel = null;
			optionalComponentsExpFileNameGel = null;
		}
	}

	@Override
	public String getOptionalExpansionKeyName() {
		return( getGenFileRec().getOptionalExpansionKeyName() );
	}

	@Override
	public void setOptionalExpansionKeyName( String value ) {
		if( getGenFileRec().getOptionalExpansionKeyName() != value ) {
			getGenFileRec().setOptionalExpansionKeyName( value );
		}
	}

	@Override
	public Long getOptionalExpansionKeyNameTenantId() {
		return( getGenFileRec().getOptionalExpansionKeyNameTenantId() );
	}

	@Override
	public void setOptionalExpansionKeyNameTenantId( Long value ) {
		if( getGenFileRec().getOptionalExpansionKeyNameTenantId() != value ) {
			getGenFileRec().setOptionalExpansionKeyNameTenantId( value );
			optionalComponentsSrcBundleGel = null;
			optionalComponentsBasePackageGel = null;
			optionalComponentsModuleNameGel = null;
			optionalComponentsSubPackageGel = null;
			optionalComponentsExpClassGel = null;
			optionalComponentsExpKeyNameGel = null;
			optionalComponentsExpFileNameGel = null;
		}
	}

	@Override
	public Long getOptionalExpansionKeyNameGelCacheId() {
		return( getGenFileRec().getOptionalExpansionKeyNameGelCacheId() );
	}

	@Override
	public void setOptionalExpansionKeyNameGelCacheId( Long value ) {
		if( getGenFileRec().getOptionalExpansionKeyNameGelCacheId() != value ) {
			getGenFileRec().setOptionalExpansionKeyNameGelCacheId( value );
			optionalComponentsSrcBundleGel = null;
			optionalComponentsBasePackageGel = null;
			optionalComponentsModuleNameGel = null;
			optionalComponentsSubPackageGel = null;
			optionalComponentsExpClassGel = null;
			optionalComponentsExpKeyNameGel = null;
			optionalComponentsExpFileNameGel = null;
		}
	}

	@Override
	public Long getOptionalExpansionKeyNameGelId() {
		return( getGenFileRec().getOptionalExpansionKeyNameGelId() );
	}

	@Override
	public void setOptionalExpansionKeyNameGelId( Long value ) {
		if( getGenFileRec().getOptionalExpansionKeyNameGelId() != value ) {
			getGenFileRec().setOptionalExpansionKeyNameGelId( value );
			optionalComponentsSrcBundleGel = null;
			optionalComponentsBasePackageGel = null;
			optionalComponentsModuleNameGel = null;
			optionalComponentsSubPackageGel = null;
			optionalComponentsExpClassGel = null;
			optionalComponentsExpKeyNameGel = null;
			optionalComponentsExpFileNameGel = null;
		}
	}

	@Override
	public String getOptionalExpansionFileName() {
		return( getGenFileRec().getOptionalExpansionFileName() );
	}

	@Override
	public void setOptionalExpansionFileName( String value ) {
		if( getGenFileRec().getOptionalExpansionFileName() != value ) {
			getGenFileRec().setOptionalExpansionFileName( value );
		}
	}

	@Override
	public Long getOptionalExpansionFileNameTenantId() {
		return( getGenFileRec().getOptionalExpansionFileNameTenantId() );
	}

	@Override
	public void setOptionalExpansionFileNameTenantId( Long value ) {
		if( getGenFileRec().getOptionalExpansionFileNameTenantId() != value ) {
			getGenFileRec().setOptionalExpansionFileNameTenantId( value );
			optionalComponentsSrcBundleGel = null;
			optionalComponentsBasePackageGel = null;
			optionalComponentsModuleNameGel = null;
			optionalComponentsSubPackageGel = null;
			optionalComponentsExpClassGel = null;
			optionalComponentsExpKeyNameGel = null;
			optionalComponentsExpFileNameGel = null;
		}
	}

	@Override
	public Long getOptionalExpansionFileNameGelCacheId() {
		return( getGenFileRec().getOptionalExpansionFileNameGelCacheId() );
	}

	@Override
	public void setOptionalExpansionFileNameGelCacheId( Long value ) {
		if( getGenFileRec().getOptionalExpansionFileNameGelCacheId() != value ) {
			getGenFileRec().setOptionalExpansionFileNameGelCacheId( value );
			optionalComponentsSrcBundleGel = null;
			optionalComponentsBasePackageGel = null;
			optionalComponentsModuleNameGel = null;
			optionalComponentsSubPackageGel = null;
			optionalComponentsExpClassGel = null;
			optionalComponentsExpKeyNameGel = null;
			optionalComponentsExpFileNameGel = null;
		}
	}

	@Override
	public Long getOptionalExpansionFileNameGelId() {
		return( getGenFileRec().getOptionalExpansionFileNameGelId() );
	}

	@Override
	public void setOptionalExpansionFileNameGelId( Long value ) {
		if( getGenFileRec().getOptionalExpansionFileNameGelId() != value ) {
			getGenFileRec().setOptionalExpansionFileNameGelId( value );
			optionalComponentsSrcBundleGel = null;
			optionalComponentsBasePackageGel = null;
			optionalComponentsModuleNameGel = null;
			optionalComponentsSubPackageGel = null;
			optionalComponentsExpClassGel = null;
			optionalComponentsExpKeyNameGel = null;
			optionalComponentsExpFileNameGel = null;
		}
	}

	@Override
	public IGiKbGelExecutableObj getOptionalComponentsSrcBundleGel() {
		return( getOptionalComponentsSrcBundleGel( false ) );
	}

	@Override
	public IGiKbGelExecutableObj getOptionalComponentsSrcBundleGel( boolean forceRead ) {
		if( forceRead || ( optionalComponentsSrcBundleGel == null ) ) {
			boolean anyMissing = false;
			if( getGenFileRec().getOptionalSourceBundleTenantId() == null ) {
				anyMissing = true;
			}
			if( getGenFileRec().getOptionalSourceBundleGelCacheId() == null ) {
				anyMissing = true;
			}
			if( getGenFileRec().getOptionalSourceBundleGelId() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				IGiKbGelExecutableObj obj = ((IGiKbSchemaObj)getOrigAsGenFile().getSchema()).getGelExecutableTableObj().readGelExecutableByPIdx( getGenFileRec().getOptionalSourceBundleTenantId(),
					getGenFileRec().getOptionalSourceBundleGelCacheId(),
					getGenFileRec().getOptionalSourceBundleGelId() );
				optionalComponentsSrcBundleGel = obj;
			}
		}
		return( optionalComponentsSrcBundleGel );
	}

	@Override
	public IGiKbGelExecutableObj getOptionalComponentsBasePackageGel() {
		return( getOptionalComponentsBasePackageGel( false ) );
	}

	@Override
	public IGiKbGelExecutableObj getOptionalComponentsBasePackageGel( boolean forceRead ) {
		if( forceRead || ( optionalComponentsBasePackageGel == null ) ) {
			boolean anyMissing = false;
			if( getGenFileRec().getOptionalBasePackageTenantId() == null ) {
				anyMissing = true;
			}
			if( getGenFileRec().getOptionalBasePackageGelCacheId() == null ) {
				anyMissing = true;
			}
			if( getGenFileRec().getOptionalBasePackageGelId() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				IGiKbGelExecutableObj obj = ((IGiKbSchemaObj)getOrigAsGenFile().getSchema()).getGelExecutableTableObj().readGelExecutableByPIdx( getGenFileRec().getOptionalBasePackageTenantId(),
					getGenFileRec().getOptionalBasePackageGelCacheId(),
					getGenFileRec().getOptionalBasePackageGelId() );
				optionalComponentsBasePackageGel = obj;
			}
		}
		return( optionalComponentsBasePackageGel );
	}

	@Override
	public IGiKbGelExecutableObj getOptionalComponentsModuleNameGel() {
		return( getOptionalComponentsModuleNameGel( false ) );
	}

	@Override
	public IGiKbGelExecutableObj getOptionalComponentsModuleNameGel( boolean forceRead ) {
		if( forceRead || ( optionalComponentsModuleNameGel == null ) ) {
			boolean anyMissing = false;
			if( getGenFileRec().getOptionalModuleNameTenantId() == null ) {
				anyMissing = true;
			}
			if( getGenFileRec().getOptionalModuleNameGelCacheId() == null ) {
				anyMissing = true;
			}
			if( getGenFileRec().getOptionalModuleNameGelId() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				IGiKbGelExecutableObj obj = ((IGiKbSchemaObj)getOrigAsGenFile().getSchema()).getGelExecutableTableObj().readGelExecutableByPIdx( getGenFileRec().getOptionalModuleNameTenantId(),
					getGenFileRec().getOptionalModuleNameGelCacheId(),
					getGenFileRec().getOptionalModuleNameGelId() );
				optionalComponentsModuleNameGel = obj;
			}
		}
		return( optionalComponentsModuleNameGel );
	}

	@Override
	public IGiKbGelExecutableObj getOptionalComponentsSubPackageGel() {
		return( getOptionalComponentsSubPackageGel( false ) );
	}

	@Override
	public IGiKbGelExecutableObj getOptionalComponentsSubPackageGel( boolean forceRead ) {
		if( forceRead || ( optionalComponentsSubPackageGel == null ) ) {
			boolean anyMissing = false;
			if( getGenFileRec().getOptionalSubPackageTenantId() == null ) {
				anyMissing = true;
			}
			if( getGenFileRec().getOptionalSubPackageGelCacheId() == null ) {
				anyMissing = true;
			}
			if( getGenFileRec().getOptionalSubPackageGelId() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				IGiKbGelExecutableObj obj = ((IGiKbSchemaObj)getOrigAsGenFile().getSchema()).getGelExecutableTableObj().readGelExecutableByPIdx( getGenFileRec().getOptionalSubPackageTenantId(),
					getGenFileRec().getOptionalSubPackageGelCacheId(),
					getGenFileRec().getOptionalSubPackageGelId() );
				optionalComponentsSubPackageGel = obj;
			}
		}
		return( optionalComponentsSubPackageGel );
	}

	@Override
	public IGiKbGelExecutableObj getOptionalComponentsExpClassGel() {
		return( getOptionalComponentsExpClassGel( false ) );
	}

	@Override
	public IGiKbGelExecutableObj getOptionalComponentsExpClassGel( boolean forceRead ) {
		if( forceRead || ( optionalComponentsExpClassGel == null ) ) {
			boolean anyMissing = false;
			if( getGenFileRec().getOptionalExpansionClassNameTenantId() == null ) {
				anyMissing = true;
			}
			if( getGenFileRec().getOptionalExpansionClassNameGelCacheId() == null ) {
				anyMissing = true;
			}
			if( getGenFileRec().getOptionalExpansionClassNameGelId() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				IGiKbGelExecutableObj obj = ((IGiKbSchemaObj)getOrigAsGenFile().getSchema()).getGelExecutableTableObj().readGelExecutableByPIdx( getGenFileRec().getOptionalExpansionClassNameTenantId(),
					getGenFileRec().getOptionalExpansionClassNameGelCacheId(),
					getGenFileRec().getOptionalExpansionClassNameGelId() );
				optionalComponentsExpClassGel = obj;
			}
		}
		return( optionalComponentsExpClassGel );
	}

	@Override
	public IGiKbGelExecutableObj getOptionalComponentsExpKeyNameGel() {
		return( getOptionalComponentsExpKeyNameGel( false ) );
	}

	@Override
	public IGiKbGelExecutableObj getOptionalComponentsExpKeyNameGel( boolean forceRead ) {
		if( forceRead || ( optionalComponentsExpKeyNameGel == null ) ) {
			boolean anyMissing = false;
			if( getGenFileRec().getOptionalExpansionKeyNameTenantId() == null ) {
				anyMissing = true;
			}
			if( getGenFileRec().getOptionalExpansionKeyNameGelCacheId() == null ) {
				anyMissing = true;
			}
			if( getGenFileRec().getOptionalExpansionKeyNameGelId() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				IGiKbGelExecutableObj obj = ((IGiKbSchemaObj)getOrigAsGenFile().getSchema()).getGelExecutableTableObj().readGelExecutableByPIdx( getGenFileRec().getOptionalExpansionKeyNameTenantId(),
					getGenFileRec().getOptionalExpansionKeyNameGelCacheId(),
					getGenFileRec().getOptionalExpansionKeyNameGelId() );
				optionalComponentsExpKeyNameGel = obj;
			}
		}
		return( optionalComponentsExpKeyNameGel );
	}

	@Override
	public IGiKbGelExecutableObj getOptionalComponentsExpFileNameGel() {
		return( getOptionalComponentsExpFileNameGel( false ) );
	}

	@Override
	public IGiKbGelExecutableObj getOptionalComponentsExpFileNameGel( boolean forceRead ) {
		if( forceRead || ( optionalComponentsExpFileNameGel == null ) ) {
			boolean anyMissing = false;
			if( getGenFileRec().getOptionalExpansionFileNameTenantId() == null ) {
				anyMissing = true;
			}
			if( getGenFileRec().getOptionalExpansionFileNameGelCacheId() == null ) {
				anyMissing = true;
			}
			if( getGenFileRec().getOptionalExpansionFileNameGelId() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				IGiKbGelExecutableObj obj = ((IGiKbSchemaObj)getOrigAsGenFile().getSchema()).getGelExecutableTableObj().readGelExecutableByPIdx( getGenFileRec().getOptionalExpansionFileNameTenantId(),
					getGenFileRec().getOptionalExpansionFileNameGelCacheId(),
					getGenFileRec().getOptionalExpansionFileNameGelId() );
				optionalComponentsExpFileNameGel = obj;
			}
		}
		return( optionalComponentsExpFileNameGel );
	}

	@Override
	public void copyRecToOrig() {
		IGiKbGenFile origRec = getOrigAsGenFile().getGenFileRec();
		IGiKbGenFile myRec = getGenFileRec();
		origRec.set( myRec );
	}

	@Override
	public void copyOrigToRec() {
		IGiKbGenFile origRec = getOrigAsGenFile().getGenFileRec();
		IGiKbGenFile myRec = getGenFileRec();
		myRec.set( origRec );
	}
}
