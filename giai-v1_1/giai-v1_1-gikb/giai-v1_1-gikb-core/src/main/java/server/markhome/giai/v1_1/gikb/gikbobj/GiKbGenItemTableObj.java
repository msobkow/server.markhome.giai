// Description: Java 25 Table Object implementation for GenItem.

/*
 *	server.markhome.giai.GiKb
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	server.markhome.giai.gikb - Guided Intelligence Architecture Implementation v1.1.42 GiKB - Guided Intelligence Knowledge Base
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *	
 *	Licensed under the GNU General Public License, Version 3.0 or later with classpath exception, or under a Commercial License
 *	purchased from Mark Stephen Sobkow by contacting him at mark.sobkow@gmail.com and negotiating terms to cover your legal
 *	requirements for your product and tool development plans, arrange payment using Canadian legal currency transfer facilities,
 *	and receive your customized Commercial License granting permission to extend and enhance the GNU GPL 3.0 or later licensed
 *	code base that comprises the Guided Intelligence Knowledge Base definition and implementation.
 *	
 *	In the event that you purchase a Commercial Development License, your License will be terminated if your organization distributes the application source
 *	code externally, allows external users to access the resulting applications, or the organization is rebranded, merged, or restructured, or if you violate
 *	International or Canadian Legal Restrictions on Software Development and Deployment.
 *	
 *	In the event that you purchase a Commercial Distribution License, your License will be terminated if your oganization is rebranded, merged, or restructured.
 *	
 *	In the event that you purchase a Transferrable Commercial License, your License is only terminated if your organization develops or produces illegal software
 *	tools and technologies according to International Treaty Law, or Laws of the Country of Canada, in accordance with the legal restrictions on Canadian Application
 *	Source Code Development, Deployment, and Distribution.
 *	
 *	Any one of these Licenses comprises your organization's "License". You may not use these files nor derive variations of them except in compliance with the
 *	License or Commercial License applicable to the source code files in question.
 *	
 *	Samples of the Commercial License permission grants are available at the following URL.  You should also have received samples of the commercial licenses with
 *	this module of application code or configuration and driver data.
 *	
 *		https://msobkow.github.io/mark-stephen-sobkows-licenses/
 *		file:sample-giai-v1_1-ethical-development-license.txt
 *		file:sample-giai-v1_1-ethical-deployment-license.txt
 *		file:sample-giai-v1_1-ethical-distribution-license.txt
 *		file:sample-giai-v1_1-transferrable-ethical-license.txt
 *	
 *	but do not actually grant any permissions to your organization as they have not yet been negotiated for, paid for, or delivered to your organization; they are
 *	only examples of what permissions the Commercial Licenses grant.
 *	
 *	You may obtain a copy of the General Public License at:
 *	
 *		http://gnu.org/
 *	
 *	Unless required by applicable law or agreed to in writing, software distributed under the Licenses is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
 *	either express or implied, unless required by International Law and Treaty Agreements with Canada as a Signatory as interpreted by the International Criminal Court, the Canadian
 *	Constition, the Canadian Charter of Rights, or Canadian Federal Law as interpreted by our Supreme Court of Canada.  See the Licenses for the specific language governing permissions
 *	and limitations under the Licenses.
 *	
 *	If you wish to modify and use this code without publishing your changes, or integrate it with proprietary code, please contact Mark Stephen Sobkow
 *	for a commercial license at mark.sobkow@gmail.com.
 *	
 *	SPDX-License-Identifier: GPL-3.0-or-later
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-development-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-deployment-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-distribution-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-transferrable-ethical-license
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

import server.markhome.giai.v1_1.gikb.gikbpub.*;
import server.markhome.giai.v1_1.gikb.gikbprot.*;
import server.markhome.giai.v1_1.gikb.gikb.*;
import server.markhome.giai.v1_1.gikb.gikbpubobj.*;
import server.markhome.giai.v1_1.gikb.gikbprotobj.*;

public class GiKbGenItemTableObj
	implements IGiKbGenItemTableObj
{
	protected IGiKbSchemaObj schema;
	protected static int runtimeClassCode = IGiKbGenItem.CLASS_CODE;
	protected static final int backingClassCode = IGiKbGenItem.CLASS_CODE;
	private Map<IGiKbGenItemPKey, IGiKbGenItemObj> members;
	private Map<IGiKbGenItemPKey, IGiKbGenItemObj> allGenItem;
	private Map< IGiKbGenItemByTenantIdxKey,
		Map<IGiKbGenItemPKey, IGiKbGenItemObj > > indexByTenantIdx;
	private Map< IGiKbGenItemByCartIdxKey,
		Map<IGiKbGenItemPKey, IGiKbGenItemObj > > indexByCartIdx;
	private Map< IGiKbGenItemByRuleTypeIdxKey,
		Map<IGiKbGenItemPKey, IGiKbGenItemObj > > indexByRuleTypeIdx;
	private Map< IGiKbGenItemByToolSetIdxKey,
		Map<IGiKbGenItemPKey, IGiKbGenItemObj > > indexByToolSetIdx;
	private Map< IGiKbGenItemByScopeIdxKey,
		Map<IGiKbGenItemPKey, IGiKbGenItemObj > > indexByScopeIdx;
	private Map< IGiKbGenItemByGenDefIdxKey,
		Map<IGiKbGenItemPKey, IGiKbGenItemObj > > indexByGenDefIdx;
	private Map< IGiKbGenItemByAltIdxKey,
		IGiKbGenItemObj > indexByAltIdx;
	private Map< IGiKbGenItemByGelExecIdxKey,
		Map<IGiKbGenItemPKey, IGiKbGenItemObj > > indexByGelExecIdx;
	private Map< IGiKbGenItemByProbeIdxKey,
		Map<IGiKbGenItemPKey, IGiKbGenItemObj > > indexByProbeIdx;
	public static String TABLE_NAME = "GenItem";
	public static String TABLE_DBNAME = "kbgenitem";

	public GiKbGenItemTableObj() {
		schema = null;
		members = new HashMap<IGiKbGenItemPKey, IGiKbGenItemObj>();
		allGenItem = null;
		indexByTenantIdx = null;
		indexByCartIdx = null;
		indexByRuleTypeIdx = null;
		indexByToolSetIdx = null;
		indexByScopeIdx = null;
		indexByGenDefIdx = null;
		indexByAltIdx = null;
		indexByGelExecIdx = null;
		indexByProbeIdx = null;
	}

	public GiKbGenItemTableObj( IGiKbSchemaObj argSchema ) {
		schema = (IGiKbSchemaObj)argSchema;
		members = new HashMap<IGiKbGenItemPKey, IGiKbGenItemObj>();
		allGenItem = null;
		indexByTenantIdx = null;
		indexByCartIdx = null;
		indexByRuleTypeIdx = null;
		indexByToolSetIdx = null;
		indexByScopeIdx = null;
		indexByGenDefIdx = null;
		indexByAltIdx = null;
		indexByGelExecIdx = null;
		indexByProbeIdx = null;
	}
	
	/**
	 *	Get class code always returns the runtime class code for the objects, which is not stable until the application is done initializing and registering its objects.
	 *
	 *	@return runtime classcode
	 */ 
	@Override
	public int getClassCode() {
		return GiKbGenItemTableObj.getRuntimeClassCode();
	}	

	/**
	 *	Get the backing store schema's class code, which is hard-coded into the object hierarchy.
	 *
	 *	@return The hardcoded backing store class code for this object, which is only valid in that schema.
	 */
	public static int getBackingClassCode() {
		return( backingClassCode );
	}

	/**
	 *	Get the runtime class code for this table; this value is only stable after the application is fully initialized.
	 *
	 *	@return runtimeClassCode
	 */
	public static int getRuntimeClassCode() {
		return( runtimeClassCode );
	}

	/**
	 *	Set the runtime class code for this table; this is done only during application initialization by the SchemaObj's <tt>initClassCodes()</tt> static method,
	 *	which will only set the class codes once and never again.  Once set, the class codes are immutable within the application.
	 *	Application programmers should never invoke this method, so it has package access only.
	 *
	 *	@param	argNewClassCode	The runtime class code to be used by clients and integrated application logic to identify this table of this schema.
	 */
	static void setRuntimeClassCode(int argNewClassCode ) {
		if (argNewClassCode <= 0) {
			throw new CFArgumentUnderflowException(GiKbGenItemTableObj.class, "setRuntimeClassCode", 1, "argNewClassCode", argNewClassCode, 1);
		}
		runtimeClassCode = argNewClassCode;
	}

	@Override
	public IGiKbSchemaObj getSchema() {
		return( schema );
	}

	@Override
	public void setSchema( IGiKbSchemaObj value ) {
		schema = (IGiKbSchemaObj)value;
	}

	@Override
	public String getTableName() {
		return( TABLE_NAME );
	}

	@Override
	public String getTableDbName() {
		return( TABLE_DBNAME );
	}

	@Override
	public Class getObjQualifyingClass() {
		return( null );
	}


	@Override
	public void minimizeMemory() {
		allGenItem = null;
		indexByTenantIdx = null;
		indexByCartIdx = null;
		indexByRuleTypeIdx = null;
		indexByToolSetIdx = null;
		indexByScopeIdx = null;
		indexByGenDefIdx = null;
		indexByAltIdx = null;
		indexByGelExecIdx = null;
		indexByProbeIdx = null;
		List<IGiKbGenItemObj> toForget = new LinkedList<IGiKbGenItemObj>();
		IGiKbGenItemObj cur = null;
		Iterator<IGiKbGenItemObj> iter = members.values().iterator();
		while( iter.hasNext() ) {
			cur = iter.next();
			toForget.add( cur );
		}
		iter = toForget.iterator();
		while( iter.hasNext() ) {
			cur = iter.next();
			cur.forget();
		}
	}
	/**
	 *	If your implementation subclasses the objects,
	 *	you'll want to overload the constructByClassCode()
	 *	implementation to return your implementation's
	 *	instances instead of the base implementation.
	 *
	 *	This is the sole factory for instances derived from
	 *	GiKbGenItemObj.
	 */
	@Override
	public IGiKbGenItemObj newInstance() {
		IGiKbGenItemObj inst = new GiKbGenItemObj( schema );
		return( inst );
	}

	/**
	 *	If your implementation subclasses the objects,
	 *	you'll want to overload the constructByClassCode()
	 *	implementation to return your implementation's
	 *	instances instead of the base implementation.
	 *
	 *	This is the sole factory for instances derived from
	 *	GiKbGenItemObj.
	 */
	@Override
	public IGiKbGenItemEditObj newEditInstance( IGiKbGenItemObj orig ) {
		IGiKbGenItemEditObj edit = new GiKbGenItemEditObj( orig );
		return( edit );
	}

	@Override
	public IGiKbGenItemObj constructByClassCode( int backingClassCode ) {
		IGiKbGenItemObj obj = null;
		if( backingClassCode == IGiKbGenItem.CLASS_CODE) {
			obj = ((IGiKbSchemaObj)schema).getGenItemTableObj().newInstance();
		}
		else if( backingClassCode == IGiKbGenIterator.CLASS_CODE ) {
			obj = ((IGiKbSchemaObj)schema).getGenIteratorTableObj().newInstance();
		}
		else if( backingClassCode == IGiKbGenReference.CLASS_CODE ) {
			obj = ((IGiKbSchemaObj)schema).getGenReferenceTableObj().newInstance();
		}
		else if( backingClassCode == IGiKbGenRule.CLASS_CODE ) {
			obj = ((IGiKbSchemaObj)schema).getGenRuleTableObj().newInstance();
		}
		else if( backingClassCode == IGiKbGenTrunc.CLASS_CODE ) {
			obj = ((IGiKbSchemaObj)schema).getGenTruncTableObj().newInstance();
		}
		else if( backingClassCode == IGiKbGenFile.CLASS_CODE ) {
			obj = ((IGiKbSchemaObj)schema).getGenFileTableObj().newInstance();
		}
		else if( backingClassCode == IGiKbGenBind.CLASS_CODE ) {
			obj = ((IGiKbSchemaObj)schema).getGenBindTableObj().newInstance();
		}
		return( obj );
	}

	@Override
	public IGiKbGenItemObj realiseGenItem( IGiKbGenItemObj Obj ) {
		IGiKbGenItemObj obj = Obj;
		IGiKbGenItemPKey pkey = obj.getPKey();
		IGiKbGenItemObj keepObj = null;
		if( members.containsKey( pkey ) && ( null != members.get( pkey ) ) ) {
			IGiKbGenItemObj existingObj = members.get( pkey );
			keepObj = existingObj;

			/*
			 *	We always rebind the data because if we're being called, some index has
			 *	been updated and is refreshing it's data, which may or may not have changed
			 */

			// Detach object from alternate and duplicate indexes, leave PKey alone

			if( indexByTenantIdx != null ) {
				IGiKbGenItemByTenantIdxKey keyTenantIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<IGiKbGenItemPKey, IGiKbGenItemObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.remove( keepObj.getPKey() );
					if( mapTenantIdx.size() <= 0 ) {
						indexByTenantIdx.remove( keyTenantIdx );
					}
				}
			}

			if( indexByCartIdx != null ) {
				IGiKbGenItemByCartIdxKey keyCartIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByCartIdxKey();
				keyCartIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyCartIdx.setRequiredCartridgeId( keepObj.getRequiredCartridgeId() );
				Map<IGiKbGenItemPKey, IGiKbGenItemObj > mapCartIdx = indexByCartIdx.get( keyCartIdx );
				if( mapCartIdx != null ) {
					mapCartIdx.remove( keepObj.getPKey() );
					if( mapCartIdx.size() <= 0 ) {
						indexByCartIdx.remove( keyCartIdx );
					}
				}
			}

			if( indexByRuleTypeIdx != null ) {
				IGiKbGenItemByRuleTypeIdxKey keyRuleTypeIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByRuleTypeIdxKey();
				keyRuleTypeIdx.setRequiredRuleTypeId( keepObj.getRequiredRuleTypeId() );
				Map<IGiKbGenItemPKey, IGiKbGenItemObj > mapRuleTypeIdx = indexByRuleTypeIdx.get( keyRuleTypeIdx );
				if( mapRuleTypeIdx != null ) {
					mapRuleTypeIdx.remove( keepObj.getPKey() );
					if( mapRuleTypeIdx.size() <= 0 ) {
						indexByRuleTypeIdx.remove( keyRuleTypeIdx );
					}
				}
			}

			if( indexByToolSetIdx != null ) {
				IGiKbGenItemByToolSetIdxKey keyToolSetIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByToolSetIdxKey();
				keyToolSetIdx.setRequiredToolSetId( keepObj.getRequiredToolSetId() );
				Map<IGiKbGenItemPKey, IGiKbGenItemObj > mapToolSetIdx = indexByToolSetIdx.get( keyToolSetIdx );
				if( mapToolSetIdx != null ) {
					mapToolSetIdx.remove( keepObj.getPKey() );
					if( mapToolSetIdx.size() <= 0 ) {
						indexByToolSetIdx.remove( keyToolSetIdx );
					}
				}
			}

			if( indexByScopeIdx != null ) {
				IGiKbGenItemByScopeIdxKey keyScopeIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByScopeIdxKey();
				keyScopeIdx.setOptionalScopeDefId( keepObj.getOptionalScopeDefId() );
				Map<IGiKbGenItemPKey, IGiKbGenItemObj > mapScopeIdx = indexByScopeIdx.get( keyScopeIdx );
				if( mapScopeIdx != null ) {
					mapScopeIdx.remove( keepObj.getPKey() );
					if( mapScopeIdx.size() <= 0 ) {
						indexByScopeIdx.remove( keyScopeIdx );
					}
				}
			}

			if( indexByGenDefIdx != null ) {
				IGiKbGenItemByGenDefIdxKey keyGenDefIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByGenDefIdxKey();
				keyGenDefIdx.setRequiredGenDefId( keepObj.getRequiredGenDefId() );
				Map<IGiKbGenItemPKey, IGiKbGenItemObj > mapGenDefIdx = indexByGenDefIdx.get( keyGenDefIdx );
				if( mapGenDefIdx != null ) {
					mapGenDefIdx.remove( keepObj.getPKey() );
					if( mapGenDefIdx.size() <= 0 ) {
						indexByGenDefIdx.remove( keyGenDefIdx );
					}
				}
			}

			if( indexByAltIdx != null ) {
				IGiKbGenItemByAltIdxKey keyAltIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByAltIdxKey();
				keyAltIdx.setRequiredName( keepObj.getRequiredName() );
				keyAltIdx.setRequiredToolSetId( keepObj.getRequiredToolSetId() );
				keyAltIdx.setOptionalScopeDefId( keepObj.getOptionalScopeDefId() );
				keyAltIdx.setRequiredGenDefId( keepObj.getRequiredGenDefId() );
				indexByAltIdx.remove( keyAltIdx );
			}

			if( indexByGelExecIdx != null ) {
				IGiKbGenItemByGelExecIdxKey keyGelExecIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByGelExecIdxKey();
				keyGelExecIdx.setOptionalGelExecutableTenantId( keepObj.getOptionalGelExecutableTenantId() );
				keyGelExecIdx.setOptionalGelExecutableGelCacheId( keepObj.getOptionalGelExecutableGelCacheId() );
				keyGelExecIdx.setOptionalGelExecutableId( keepObj.getOptionalGelExecutableId() );
				Map<IGiKbGenItemPKey, IGiKbGenItemObj > mapGelExecIdx = indexByGelExecIdx.get( keyGelExecIdx );
				if( mapGelExecIdx != null ) {
					mapGelExecIdx.remove( keepObj.getPKey() );
					if( mapGelExecIdx.size() <= 0 ) {
						indexByGelExecIdx.remove( keyGelExecIdx );
					}
				}
			}

			if( indexByProbeIdx != null ) {
				IGiKbGenItemByProbeIdxKey keyProbeIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByProbeIdxKey();
				keyProbeIdx.setOptionalProbeTenantId( keepObj.getOptionalProbeTenantId() );
				keyProbeIdx.setOptionalProbeCartridgeId( keepObj.getOptionalProbeCartridgeId() );
				keyProbeIdx.setOptionalProbeGenItemId( keepObj.getOptionalProbeGenItemId() );
				Map<IGiKbGenItemPKey, IGiKbGenItemObj > mapProbeIdx = indexByProbeIdx.get( keyProbeIdx );
				if( mapProbeIdx != null ) {
					mapProbeIdx.remove( keepObj.getPKey() );
					if( mapProbeIdx.size() <= 0 ) {
						indexByProbeIdx.remove( keyProbeIdx );
					}
				}
			}

			keepObj.setRec( Obj.getRec() );
			// Attach new object to alternate and duplicate indexes -- PKey stay stable

			if( indexByTenantIdx != null ) {
				IGiKbGenItemByTenantIdxKey keyTenantIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<IGiKbGenItemPKey, IGiKbGenItemObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByCartIdx != null ) {
				IGiKbGenItemByCartIdxKey keyCartIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByCartIdxKey();
				keyCartIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyCartIdx.setRequiredCartridgeId( keepObj.getRequiredCartridgeId() );
				Map<IGiKbGenItemPKey, IGiKbGenItemObj > mapCartIdx = indexByCartIdx.get( keyCartIdx );
				if( mapCartIdx != null ) {
					mapCartIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByRuleTypeIdx != null ) {
				IGiKbGenItemByRuleTypeIdxKey keyRuleTypeIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByRuleTypeIdxKey();
				keyRuleTypeIdx.setRequiredRuleTypeId( keepObj.getRequiredRuleTypeId() );
				Map<IGiKbGenItemPKey, IGiKbGenItemObj > mapRuleTypeIdx = indexByRuleTypeIdx.get( keyRuleTypeIdx );
				if( mapRuleTypeIdx != null ) {
					mapRuleTypeIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByToolSetIdx != null ) {
				IGiKbGenItemByToolSetIdxKey keyToolSetIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByToolSetIdxKey();
				keyToolSetIdx.setRequiredToolSetId( keepObj.getRequiredToolSetId() );
				Map<IGiKbGenItemPKey, IGiKbGenItemObj > mapToolSetIdx = indexByToolSetIdx.get( keyToolSetIdx );
				if( mapToolSetIdx != null ) {
					mapToolSetIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByScopeIdx != null ) {
				IGiKbGenItemByScopeIdxKey keyScopeIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByScopeIdxKey();
				keyScopeIdx.setOptionalScopeDefId( keepObj.getOptionalScopeDefId() );
				Map<IGiKbGenItemPKey, IGiKbGenItemObj > mapScopeIdx = indexByScopeIdx.get( keyScopeIdx );
				if( mapScopeIdx != null ) {
					mapScopeIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByGenDefIdx != null ) {
				IGiKbGenItemByGenDefIdxKey keyGenDefIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByGenDefIdxKey();
				keyGenDefIdx.setRequiredGenDefId( keepObj.getRequiredGenDefId() );
				Map<IGiKbGenItemPKey, IGiKbGenItemObj > mapGenDefIdx = indexByGenDefIdx.get( keyGenDefIdx );
				if( mapGenDefIdx != null ) {
					mapGenDefIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByAltIdx != null ) {
				IGiKbGenItemByAltIdxKey keyAltIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByAltIdxKey();
				keyAltIdx.setRequiredName( keepObj.getRequiredName() );
				keyAltIdx.setRequiredToolSetId( keepObj.getRequiredToolSetId() );
				keyAltIdx.setOptionalScopeDefId( keepObj.getOptionalScopeDefId() );
				keyAltIdx.setRequiredGenDefId( keepObj.getRequiredGenDefId() );
				indexByAltIdx.put( keyAltIdx, keepObj );
			}

			if( indexByGelExecIdx != null ) {
				IGiKbGenItemByGelExecIdxKey keyGelExecIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByGelExecIdxKey();
				keyGelExecIdx.setOptionalGelExecutableTenantId( keepObj.getOptionalGelExecutableTenantId() );
				keyGelExecIdx.setOptionalGelExecutableGelCacheId( keepObj.getOptionalGelExecutableGelCacheId() );
				keyGelExecIdx.setOptionalGelExecutableId( keepObj.getOptionalGelExecutableId() );
				Map<IGiKbGenItemPKey, IGiKbGenItemObj > mapGelExecIdx = indexByGelExecIdx.get( keyGelExecIdx );
				if( mapGelExecIdx != null ) {
					mapGelExecIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByProbeIdx != null ) {
				IGiKbGenItemByProbeIdxKey keyProbeIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByProbeIdxKey();
				keyProbeIdx.setOptionalProbeTenantId( keepObj.getOptionalProbeTenantId() );
				keyProbeIdx.setOptionalProbeCartridgeId( keepObj.getOptionalProbeCartridgeId() );
				keyProbeIdx.setOptionalProbeGenItemId( keepObj.getOptionalProbeGenItemId() );
				Map<IGiKbGenItemPKey, IGiKbGenItemObj > mapProbeIdx = indexByProbeIdx.get( keyProbeIdx );
				if( mapProbeIdx != null ) {
					mapProbeIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( allGenItem != null ) {
				allGenItem.put( keepObj.getPKey(), keepObj );
			}
		}
		else {
			keepObj = obj;
			keepObj.setIsNew( false );

			// Attach new object to PKey, all, alternate, and duplicate indexes
			members.put( keepObj.getPKey(), keepObj );
			if( allGenItem != null ) {
				allGenItem.put( keepObj.getPKey(), keepObj );
			}

			if( indexByTenantIdx != null ) {
				IGiKbGenItemByTenantIdxKey keyTenantIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<IGiKbGenItemPKey, IGiKbGenItemObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByCartIdx != null ) {
				IGiKbGenItemByCartIdxKey keyCartIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByCartIdxKey();
				keyCartIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyCartIdx.setRequiredCartridgeId( keepObj.getRequiredCartridgeId() );
				Map<IGiKbGenItemPKey, IGiKbGenItemObj > mapCartIdx = indexByCartIdx.get( keyCartIdx );
				if( mapCartIdx != null ) {
					mapCartIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByRuleTypeIdx != null ) {
				IGiKbGenItemByRuleTypeIdxKey keyRuleTypeIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByRuleTypeIdxKey();
				keyRuleTypeIdx.setRequiredRuleTypeId( keepObj.getRequiredRuleTypeId() );
				Map<IGiKbGenItemPKey, IGiKbGenItemObj > mapRuleTypeIdx = indexByRuleTypeIdx.get( keyRuleTypeIdx );
				if( mapRuleTypeIdx != null ) {
					mapRuleTypeIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByToolSetIdx != null ) {
				IGiKbGenItemByToolSetIdxKey keyToolSetIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByToolSetIdxKey();
				keyToolSetIdx.setRequiredToolSetId( keepObj.getRequiredToolSetId() );
				Map<IGiKbGenItemPKey, IGiKbGenItemObj > mapToolSetIdx = indexByToolSetIdx.get( keyToolSetIdx );
				if( mapToolSetIdx != null ) {
					mapToolSetIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByScopeIdx != null ) {
				IGiKbGenItemByScopeIdxKey keyScopeIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByScopeIdxKey();
				keyScopeIdx.setOptionalScopeDefId( keepObj.getOptionalScopeDefId() );
				Map<IGiKbGenItemPKey, IGiKbGenItemObj > mapScopeIdx = indexByScopeIdx.get( keyScopeIdx );
				if( mapScopeIdx != null ) {
					mapScopeIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByGenDefIdx != null ) {
				IGiKbGenItemByGenDefIdxKey keyGenDefIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByGenDefIdxKey();
				keyGenDefIdx.setRequiredGenDefId( keepObj.getRequiredGenDefId() );
				Map<IGiKbGenItemPKey, IGiKbGenItemObj > mapGenDefIdx = indexByGenDefIdx.get( keyGenDefIdx );
				if( mapGenDefIdx != null ) {
					mapGenDefIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByAltIdx != null ) {
				IGiKbGenItemByAltIdxKey keyAltIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByAltIdxKey();
				keyAltIdx.setRequiredName( keepObj.getRequiredName() );
				keyAltIdx.setRequiredToolSetId( keepObj.getRequiredToolSetId() );
				keyAltIdx.setOptionalScopeDefId( keepObj.getOptionalScopeDefId() );
				keyAltIdx.setRequiredGenDefId( keepObj.getRequiredGenDefId() );
				indexByAltIdx.put( keyAltIdx, keepObj );
			}

			if( indexByGelExecIdx != null ) {
				IGiKbGenItemByGelExecIdxKey keyGelExecIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByGelExecIdxKey();
				keyGelExecIdx.setOptionalGelExecutableTenantId( keepObj.getOptionalGelExecutableTenantId() );
				keyGelExecIdx.setOptionalGelExecutableGelCacheId( keepObj.getOptionalGelExecutableGelCacheId() );
				keyGelExecIdx.setOptionalGelExecutableId( keepObj.getOptionalGelExecutableId() );
				Map<IGiKbGenItemPKey, IGiKbGenItemObj > mapGelExecIdx = indexByGelExecIdx.get( keyGelExecIdx );
				if( mapGelExecIdx != null ) {
					mapGelExecIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByProbeIdx != null ) {
				IGiKbGenItemByProbeIdxKey keyProbeIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByProbeIdxKey();
				keyProbeIdx.setOptionalProbeTenantId( keepObj.getOptionalProbeTenantId() );
				keyProbeIdx.setOptionalProbeCartridgeId( keepObj.getOptionalProbeCartridgeId() );
				keyProbeIdx.setOptionalProbeGenItemId( keepObj.getOptionalProbeGenItemId() );
				Map<IGiKbGenItemPKey, IGiKbGenItemObj > mapProbeIdx = indexByProbeIdx.get( keyProbeIdx );
				if( mapProbeIdx != null ) {
					mapProbeIdx.put( keepObj.getPKey(), keepObj );
				}
			}

		}
		return( keepObj );
	}

	@Override
	public IGiKbGenItemObj createGenItem( IGiKbGenItemObj Obj ) {
		IGiKbGenItemObj obj = Obj;
		IGiKbGenItem rec = obj.getGenItemRec();
		schema.getGiKbBackingStore().getTableGenItem().createGenItem(
			null,
			rec );
		obj.copyRecToPKey();
		if( obj.getClassCode() == runtimeClassCode ) {
			obj = (IGiKbGenItemObj)(obj.realise());
		}
		obj.endEdit();
		return( obj );
	}

	@Override
	public IGiKbGenItemObj readGenItem( IGiKbGenItemPKey pkey ) {
		return( readGenItem( pkey, false ) );
	}

	@Override
	public IGiKbGenItemObj readGenItem( IGiKbGenItemPKey pkey, boolean forceRead ) {
		IGiKbGenItemObj obj = null;
		if( ( ! forceRead ) && members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		else {
			IGiKbGenItem readRec = schema.getGiKbBackingStore().getTableGenItem().readDerivedByItemIdIdx( null,
						pkey.getRequiredTenantId(),
						pkey.getRequiredCartridgeId(),
						pkey.getRequiredItemId() );
			if( readRec != null ) {
				obj = (IGiKbGenItemObj)schema.getGenItemTableObj().constructByClassCode( readRec.getClassCode() );
				obj.setPKey( readRec.getPKey() );
				obj.setRec( readRec );
				obj = (IGiKbGenItemObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public IGiKbGenItemObj readGenItem( long TenantId,
		long CartridgeId,
		long ItemId ) {
		return( readGenItem( TenantId,
			CartridgeId,
			ItemId, false ) );
	}

	@Override
	public IGiKbGenItemObj readGenItem( long TenantId,
		long CartridgeId,
		long ItemId, boolean forceRead ) {
		IGiKbGenItemObj obj = null;
		IGiKbGenItem readRec = schema.getGiKbBackingStore().getTableGenItem().readDerivedByItemIdIdx( null,
			TenantId,
			CartridgeId,
			ItemId );
		if( readRec != null ) {
				obj = (IGiKbGenItemObj)schema.getGenItemTableObj().constructByClassCode( readRec.getClassCode() );
			obj.setPKey( readRec.getPKey() );
			obj.setRec( readRec );
			obj = (IGiKbGenItemObj)obj.realise();
		}
		return( obj );
	}

	@Override
	public IGiKbGenItemObj readCachedGenItem( IGiKbGenItemPKey pkey ) {
		IGiKbGenItemObj obj = null;
		if( members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		return( obj );
	}

	@Override
	public void reallyDeepDisposeGenItem( IGiKbGenItemObj obj )
	{
		final String S_ProcName = "GiKbGenItemTableObj.reallyDeepDisposeGenItem() ";
		String classCode;
		if( obj == null ) {
			return;
		}
		IGiKbGenItemPKey pkey = obj.getPKey();
		IGiKbGenItemObj existing = readCachedGenItem( pkey );
		if( existing == null ) {
			return;
		}
		members.remove( pkey );
		IGiKbGenItemByTenantIdxKey keyTenantIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByTenantIdxKey();
		keyTenantIdx.setRequiredTenantId( existing.getRequiredTenantId() );

		IGiKbGenItemByCartIdxKey keyCartIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByCartIdxKey();
		keyCartIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		keyCartIdx.setRequiredCartridgeId( existing.getRequiredCartridgeId() );

		IGiKbGenItemByRuleTypeIdxKey keyRuleTypeIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByRuleTypeIdxKey();
		keyRuleTypeIdx.setRequiredRuleTypeId( existing.getRequiredRuleTypeId() );

		IGiKbGenItemByToolSetIdxKey keyToolSetIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByToolSetIdxKey();
		keyToolSetIdx.setRequiredToolSetId( existing.getRequiredToolSetId() );

		IGiKbGenItemByScopeIdxKey keyScopeIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByScopeIdxKey();
		keyScopeIdx.setOptionalScopeDefId( existing.getOptionalScopeDefId() );

		IGiKbGenItemByGenDefIdxKey keyGenDefIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByGenDefIdxKey();
		keyGenDefIdx.setRequiredGenDefId( existing.getRequiredGenDefId() );

		IGiKbGenItemByAltIdxKey keyAltIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByAltIdxKey();
		keyAltIdx.setRequiredName( existing.getRequiredName() );
		keyAltIdx.setRequiredToolSetId( existing.getRequiredToolSetId() );
		keyAltIdx.setOptionalScopeDefId( existing.getOptionalScopeDefId() );
		keyAltIdx.setRequiredGenDefId( existing.getRequiredGenDefId() );

		IGiKbGenItemByGelExecIdxKey keyGelExecIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByGelExecIdxKey();
		keyGelExecIdx.setOptionalGelExecutableTenantId( existing.getOptionalGelExecutableTenantId() );
		keyGelExecIdx.setOptionalGelExecutableGelCacheId( existing.getOptionalGelExecutableGelCacheId() );
		keyGelExecIdx.setOptionalGelExecutableId( existing.getOptionalGelExecutableId() );

		IGiKbGenItemByProbeIdxKey keyProbeIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByProbeIdxKey();
		keyProbeIdx.setOptionalProbeTenantId( existing.getOptionalProbeTenantId() );
		keyProbeIdx.setOptionalProbeCartridgeId( existing.getOptionalProbeCartridgeId() );
		keyProbeIdx.setOptionalProbeGenItemId( existing.getOptionalProbeGenItemId() );


					schema.getGelExecutableTableObj().deepDisposeGelExecutableByPIdx( existing.getOptionalGelExecutableTenantId(),
						existing.getOptionalGelExecutableGelCacheId(),
						existing.getOptionalGelExecutableId() );

		if( indexByTenantIdx != null ) {
			if( indexByTenantIdx.containsKey( keyTenantIdx ) ) {
				indexByTenantIdx.get( keyTenantIdx ).remove( pkey );
				if( indexByTenantIdx.get( keyTenantIdx ).size() <= 0 ) {
					indexByTenantIdx.remove( keyTenantIdx );
				}
			}
		}

		if( indexByCartIdx != null ) {
			if( indexByCartIdx.containsKey( keyCartIdx ) ) {
				indexByCartIdx.get( keyCartIdx ).remove( pkey );
				if( indexByCartIdx.get( keyCartIdx ).size() <= 0 ) {
					indexByCartIdx.remove( keyCartIdx );
				}
			}
		}

		if( indexByRuleTypeIdx != null ) {
			if( indexByRuleTypeIdx.containsKey( keyRuleTypeIdx ) ) {
				indexByRuleTypeIdx.get( keyRuleTypeIdx ).remove( pkey );
				if( indexByRuleTypeIdx.get( keyRuleTypeIdx ).size() <= 0 ) {
					indexByRuleTypeIdx.remove( keyRuleTypeIdx );
				}
			}
		}

		if( indexByToolSetIdx != null ) {
			if( indexByToolSetIdx.containsKey( keyToolSetIdx ) ) {
				indexByToolSetIdx.get( keyToolSetIdx ).remove( pkey );
				if( indexByToolSetIdx.get( keyToolSetIdx ).size() <= 0 ) {
					indexByToolSetIdx.remove( keyToolSetIdx );
				}
			}
		}

		if( indexByScopeIdx != null ) {
			if( indexByScopeIdx.containsKey( keyScopeIdx ) ) {
				indexByScopeIdx.get( keyScopeIdx ).remove( pkey );
				if( indexByScopeIdx.get( keyScopeIdx ).size() <= 0 ) {
					indexByScopeIdx.remove( keyScopeIdx );
				}
			}
		}

		if( indexByGenDefIdx != null ) {
			if( indexByGenDefIdx.containsKey( keyGenDefIdx ) ) {
				indexByGenDefIdx.get( keyGenDefIdx ).remove( pkey );
				if( indexByGenDefIdx.get( keyGenDefIdx ).size() <= 0 ) {
					indexByGenDefIdx.remove( keyGenDefIdx );
				}
			}
		}

		if( indexByAltIdx != null ) {
			indexByAltIdx.remove( keyAltIdx );
		}

		if( indexByGelExecIdx != null ) {
			if( indexByGelExecIdx.containsKey( keyGelExecIdx ) ) {
				indexByGelExecIdx.get( keyGelExecIdx ).remove( pkey );
				if( indexByGelExecIdx.get( keyGelExecIdx ).size() <= 0 ) {
					indexByGelExecIdx.remove( keyGelExecIdx );
				}
			}
		}

		if( indexByProbeIdx != null ) {
			if( indexByProbeIdx.containsKey( keyProbeIdx ) ) {
				indexByProbeIdx.get( keyProbeIdx ).remove( pkey );
				if( indexByProbeIdx.get( keyProbeIdx ).size() <= 0 ) {
					indexByProbeIdx.remove( keyProbeIdx );
				}
			}
		}


	}
	@Override
	public void deepDisposeGenItem( IGiKbGenItemPKey pkey ) {
		IGiKbGenItemObj obj = readCachedGenItem( pkey );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public IGiKbGenItemObj lockGenItem( IGiKbGenItemPKey pkey ) {
		IGiKbGenItemObj locked = null;
		IGiKbGenItem lockRec = schema.getGiKbBackingStore().getTableGenItem().lockDerived( null, pkey );
		if( lockRec != null ) {
				locked = (IGiKbGenItemObj)schema.getGenItemTableObj().constructByClassCode( lockRec.getClassCode() );
			locked.setRec( lockRec );
			locked.setPKey( lockRec.getPKey() );
			locked = (IGiKbGenItemObj)locked.realise();
		}
		else {
			throw new CFCollisionDetectedException( getClass(), "lockGenItem", pkey );
		}
		return( locked );
	}

	@Override
	public List<IGiKbGenItemObj> readAllGenItem() {
		return( readAllGenItem( false ) );
	}

	@Override
	public List<IGiKbGenItemObj> readAllGenItem( boolean forceRead ) {
		final String S_ProcName = "readAllGenItem";
		if( ( allGenItem == null ) || forceRead ) {
			Map<IGiKbGenItemPKey, IGiKbGenItemObj> map = new HashMap<IGiKbGenItemPKey,IGiKbGenItemObj>();
			allGenItem = map;
			IGiKbGenItem[] recList = schema.getGiKbBackingStore().getTableGenItem().readAllDerived( null );
			IGiKbGenItem rec;
			IGiKbGenItemObj obj;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGenItemObj)schema.getGenItemTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGenItemObj realised = (IGiKbGenItemObj)obj.realise();
			}
		}
		int len = allGenItem.size();
		IGiKbGenItemObj arr[] = new IGiKbGenItemObj[len];
		Iterator<IGiKbGenItemObj> valIter = allGenItem.values().iterator();
		int idx = 0;
		while( ( idx < len ) && valIter.hasNext() ) {
			arr[idx++] = valIter.next();
		}
		if( idx < len ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"idx",
				idx,
				len );
		}
		else if( valIter.hasNext() ) {
			throw new CFArgumentOverflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
		}
		ArrayList<IGiKbGenItemObj> arrayList = new ArrayList<IGiKbGenItemObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGenItemObj> cmp = new Comparator<IGiKbGenItemObj>() {
			@Override
			public int compare( IGiKbGenItemObj lhs, IGiKbGenItemObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					IGiKbGenItemPKey lhsPKey = lhs.getPKey();
					IGiKbGenItemPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbGenItemObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGenItemObj> readCachedAllGenItem() {
		final String S_ProcName = "readCachedAllGenItem";
		ArrayList<IGiKbGenItemObj> arrayList = new ArrayList<IGiKbGenItemObj>();
		if( allGenItem != null ) {
			int len = allGenItem.size();
			IGiKbGenItemObj arr[] = new IGiKbGenItemObj[len];
			Iterator<IGiKbGenItemObj> valIter = allGenItem.values().iterator();
			int idx = 0;
			while( ( idx < len ) && valIter.hasNext() ) {
				arr[idx++] = valIter.next();
			}
			if( idx < len ) {
				throw new CFArgumentUnderflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
			}
			else if( valIter.hasNext() ) {
				throw new CFArgumentOverflowException( getClass(),
						S_ProcName,
						0,
						"idx",
						idx,
						len );
			}
			for( idx = 0; idx < len; idx ++ ) {
				arrayList.add( arr[idx] );
			}
		}
		Comparator<IGiKbGenItemObj> cmp = new Comparator<IGiKbGenItemObj>() {
			public int compare( IGiKbGenItemObj lhs, IGiKbGenItemObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					IGiKbGenItemPKey lhsPKey = lhs.getPKey();
					IGiKbGenItemPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public IGiKbGenItemObj readGenItemByItemIdIdx( long TenantId,
		long CartridgeId,
		long ItemId )
	{
		return( readGenItemByItemIdIdx( TenantId,
			CartridgeId,
			ItemId,
			false ) );
	}

	@Override
	public IGiKbGenItemObj readGenItemByItemIdIdx( long TenantId,
		long CartridgeId,
		long ItemId, boolean forceRead )
	{
		IGiKbGenItemPKey pkey = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newPKey();
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredCartridgeId( CartridgeId );
		pkey.setRequiredItemId( ItemId );
		IGiKbGenItemObj obj = readGenItem( pkey, forceRead );
		return( obj );
	}

	@Override
	public List<IGiKbGenItemObj> readGenItemByTenantIdx( long TenantId )
	{
		return( readGenItemByTenantIdx( TenantId,
			false ) );
	}

	@Override
	public List<IGiKbGenItemObj> readGenItemByTenantIdx( long TenantId,
		boolean forceRead )
	{
		final String S_ProcName = "readGenItemByTenantIdx";
		IGiKbGenItemByTenantIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		Map<IGiKbGenItemPKey, IGiKbGenItemObj> dict;
		if( indexByTenantIdx == null ) {
			indexByTenantIdx = new HashMap< IGiKbGenItemByTenantIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenItemObj > >();
		}
		if( ( ! forceRead ) && indexByTenantIdx.containsKey( key ) ) {
			dict = indexByTenantIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGenItemPKey, IGiKbGenItemObj>();
			IGiKbGenItemObj obj;
			IGiKbGenItem[] recList = schema.getGiKbBackingStore().getTableGenItem().readDerivedByTenantIdx( null,
				TenantId );
			IGiKbGenItem rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGenItemObj)schema.getGenItemTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGenItemObj realised = (IGiKbGenItemObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByTenantIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGenItemObj arr[] = new IGiKbGenItemObj[len];
		Iterator<IGiKbGenItemObj> valIter = dict.values().iterator();
		int idx = 0;
		while( ( idx < len ) && valIter.hasNext() ) {
			arr[idx++] = valIter.next();
		}
		if( idx < len ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"idx",
				idx,
				len );
		}
		else if( valIter.hasNext() ) {
			throw new CFArgumentOverflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
		}
		ArrayList<IGiKbGenItemObj> arrayList = new ArrayList<IGiKbGenItemObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGenItemObj> cmp = new Comparator<IGiKbGenItemObj>() {
			@Override
			public int compare( IGiKbGenItemObj lhs, IGiKbGenItemObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					IGiKbGenItemPKey lhsPKey = lhs.getPKey();
					IGiKbGenItemPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbGenItemObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGenItemObj> readGenItemByCartIdx( long TenantId,
		long CartridgeId )
	{
		return( readGenItemByCartIdx( TenantId,
			CartridgeId,
			false ) );
	}

	@Override
	public List<IGiKbGenItemObj> readGenItemByCartIdx( long TenantId,
		long CartridgeId,
		boolean forceRead )
	{
		final String S_ProcName = "readGenItemByCartIdx";
		IGiKbGenItemByCartIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByCartIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredCartridgeId( CartridgeId );
		Map<IGiKbGenItemPKey, IGiKbGenItemObj> dict;
		if( indexByCartIdx == null ) {
			indexByCartIdx = new HashMap< IGiKbGenItemByCartIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenItemObj > >();
		}
		if( ( ! forceRead ) && indexByCartIdx.containsKey( key ) ) {
			dict = indexByCartIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGenItemPKey, IGiKbGenItemObj>();
			IGiKbGenItemObj obj;
			IGiKbGenItem[] recList = schema.getGiKbBackingStore().getTableGenItem().readDerivedByCartIdx( null,
				TenantId,
				CartridgeId );
			IGiKbGenItem rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGenItemObj)schema.getGenItemTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGenItemObj realised = (IGiKbGenItemObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByCartIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGenItemObj arr[] = new IGiKbGenItemObj[len];
		Iterator<IGiKbGenItemObj> valIter = dict.values().iterator();
		int idx = 0;
		while( ( idx < len ) && valIter.hasNext() ) {
			arr[idx++] = valIter.next();
		}
		if( idx < len ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"idx",
				idx,
				len );
		}
		else if( valIter.hasNext() ) {
			throw new CFArgumentOverflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
		}
		ArrayList<IGiKbGenItemObj> arrayList = new ArrayList<IGiKbGenItemObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGenItemObj> cmp = new Comparator<IGiKbGenItemObj>() {
			@Override
			public int compare( IGiKbGenItemObj lhs, IGiKbGenItemObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					IGiKbGenItemPKey lhsPKey = lhs.getPKey();
					IGiKbGenItemPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbGenItemObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGenItemObj> readGenItemByRuleTypeIdx( short RuleTypeId )
	{
		return( readGenItemByRuleTypeIdx( RuleTypeId,
			false ) );
	}

	@Override
	public List<IGiKbGenItemObj> readGenItemByRuleTypeIdx( short RuleTypeId,
		boolean forceRead )
	{
		final String S_ProcName = "readGenItemByRuleTypeIdx";
		IGiKbGenItemByRuleTypeIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByRuleTypeIdxKey();
		key.setRequiredRuleTypeId( RuleTypeId );
		Map<IGiKbGenItemPKey, IGiKbGenItemObj> dict;
		if( indexByRuleTypeIdx == null ) {
			indexByRuleTypeIdx = new HashMap< IGiKbGenItemByRuleTypeIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenItemObj > >();
		}
		if( ( ! forceRead ) && indexByRuleTypeIdx.containsKey( key ) ) {
			dict = indexByRuleTypeIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGenItemPKey, IGiKbGenItemObj>();
			IGiKbGenItemObj obj;
			IGiKbGenItem[] recList = schema.getGiKbBackingStore().getTableGenItem().readDerivedByRuleTypeIdx( null,
				RuleTypeId );
			IGiKbGenItem rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGenItemObj)schema.getGenItemTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGenItemObj realised = (IGiKbGenItemObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByRuleTypeIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGenItemObj arr[] = new IGiKbGenItemObj[len];
		Iterator<IGiKbGenItemObj> valIter = dict.values().iterator();
		int idx = 0;
		while( ( idx < len ) && valIter.hasNext() ) {
			arr[idx++] = valIter.next();
		}
		if( idx < len ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"idx",
				idx,
				len );
		}
		else if( valIter.hasNext() ) {
			throw new CFArgumentOverflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
		}
		ArrayList<IGiKbGenItemObj> arrayList = new ArrayList<IGiKbGenItemObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGenItemObj> cmp = new Comparator<IGiKbGenItemObj>() {
			@Override
			public int compare( IGiKbGenItemObj lhs, IGiKbGenItemObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					IGiKbGenItemPKey lhsPKey = lhs.getPKey();
					IGiKbGenItemPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbGenItemObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGenItemObj> readGenItemByToolSetIdx( short ToolSetId )
	{
		return( readGenItemByToolSetIdx( ToolSetId,
			false ) );
	}

	@Override
	public List<IGiKbGenItemObj> readGenItemByToolSetIdx( short ToolSetId,
		boolean forceRead )
	{
		final String S_ProcName = "readGenItemByToolSetIdx";
		IGiKbGenItemByToolSetIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByToolSetIdxKey();
		key.setRequiredToolSetId( ToolSetId );
		Map<IGiKbGenItemPKey, IGiKbGenItemObj> dict;
		if( indexByToolSetIdx == null ) {
			indexByToolSetIdx = new HashMap< IGiKbGenItemByToolSetIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenItemObj > >();
		}
		if( ( ! forceRead ) && indexByToolSetIdx.containsKey( key ) ) {
			dict = indexByToolSetIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGenItemPKey, IGiKbGenItemObj>();
			IGiKbGenItemObj obj;
			IGiKbGenItem[] recList = schema.getGiKbBackingStore().getTableGenItem().readDerivedByToolSetIdx( null,
				ToolSetId );
			IGiKbGenItem rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGenItemObj)schema.getGenItemTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGenItemObj realised = (IGiKbGenItemObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByToolSetIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGenItemObj arr[] = new IGiKbGenItemObj[len];
		Iterator<IGiKbGenItemObj> valIter = dict.values().iterator();
		int idx = 0;
		while( ( idx < len ) && valIter.hasNext() ) {
			arr[idx++] = valIter.next();
		}
		if( idx < len ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"idx",
				idx,
				len );
		}
		else if( valIter.hasNext() ) {
			throw new CFArgumentOverflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
		}
		ArrayList<IGiKbGenItemObj> arrayList = new ArrayList<IGiKbGenItemObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGenItemObj> cmp = new Comparator<IGiKbGenItemObj>() {
			@Override
			public int compare( IGiKbGenItemObj lhs, IGiKbGenItemObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					IGiKbGenItemPKey lhsPKey = lhs.getPKey();
					IGiKbGenItemPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbGenItemObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGenItemObj> readGenItemByScopeIdx( Short ScopeDefId )
	{
		return( readGenItemByScopeIdx( ScopeDefId,
			false ) );
	}

	@Override
	public List<IGiKbGenItemObj> readGenItemByScopeIdx( Short ScopeDefId,
		boolean forceRead )
	{
		final String S_ProcName = "readGenItemByScopeIdx";
		IGiKbGenItemByScopeIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByScopeIdxKey();
		key.setOptionalScopeDefId( ScopeDefId );
		Map<IGiKbGenItemPKey, IGiKbGenItemObj> dict;
		if( indexByScopeIdx == null ) {
			indexByScopeIdx = new HashMap< IGiKbGenItemByScopeIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenItemObj > >();
		}
		if( ( ! forceRead ) && indexByScopeIdx.containsKey( key ) ) {
			dict = indexByScopeIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGenItemPKey, IGiKbGenItemObj>();
			IGiKbGenItemObj obj;
			IGiKbGenItem[] recList = schema.getGiKbBackingStore().getTableGenItem().readDerivedByScopeIdx( null,
				ScopeDefId );
			IGiKbGenItem rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGenItemObj)schema.getGenItemTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGenItemObj realised = (IGiKbGenItemObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByScopeIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGenItemObj arr[] = new IGiKbGenItemObj[len];
		Iterator<IGiKbGenItemObj> valIter = dict.values().iterator();
		int idx = 0;
		while( ( idx < len ) && valIter.hasNext() ) {
			arr[idx++] = valIter.next();
		}
		if( idx < len ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"idx",
				idx,
				len );
		}
		else if( valIter.hasNext() ) {
			throw new CFArgumentOverflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
		}
		ArrayList<IGiKbGenItemObj> arrayList = new ArrayList<IGiKbGenItemObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGenItemObj> cmp = new Comparator<IGiKbGenItemObj>() {
			@Override
			public int compare( IGiKbGenItemObj lhs, IGiKbGenItemObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					IGiKbGenItemPKey lhsPKey = lhs.getPKey();
					IGiKbGenItemPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbGenItemObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGenItemObj> readGenItemByGenDefIdx( short GenDefId )
	{
		return( readGenItemByGenDefIdx( GenDefId,
			false ) );
	}

	@Override
	public List<IGiKbGenItemObj> readGenItemByGenDefIdx( short GenDefId,
		boolean forceRead )
	{
		final String S_ProcName = "readGenItemByGenDefIdx";
		IGiKbGenItemByGenDefIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByGenDefIdxKey();
		key.setRequiredGenDefId( GenDefId );
		Map<IGiKbGenItemPKey, IGiKbGenItemObj> dict;
		if( indexByGenDefIdx == null ) {
			indexByGenDefIdx = new HashMap< IGiKbGenItemByGenDefIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenItemObj > >();
		}
		if( ( ! forceRead ) && indexByGenDefIdx.containsKey( key ) ) {
			dict = indexByGenDefIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGenItemPKey, IGiKbGenItemObj>();
			IGiKbGenItemObj obj;
			IGiKbGenItem[] recList = schema.getGiKbBackingStore().getTableGenItem().readDerivedByGenDefIdx( null,
				GenDefId );
			IGiKbGenItem rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGenItemObj)schema.getGenItemTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGenItemObj realised = (IGiKbGenItemObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByGenDefIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGenItemObj arr[] = new IGiKbGenItemObj[len];
		Iterator<IGiKbGenItemObj> valIter = dict.values().iterator();
		int idx = 0;
		while( ( idx < len ) && valIter.hasNext() ) {
			arr[idx++] = valIter.next();
		}
		if( idx < len ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"idx",
				idx,
				len );
		}
		else if( valIter.hasNext() ) {
			throw new CFArgumentOverflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
		}
		ArrayList<IGiKbGenItemObj> arrayList = new ArrayList<IGiKbGenItemObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGenItemObj> cmp = new Comparator<IGiKbGenItemObj>() {
			@Override
			public int compare( IGiKbGenItemObj lhs, IGiKbGenItemObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					IGiKbGenItemPKey lhsPKey = lhs.getPKey();
					IGiKbGenItemPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbGenItemObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public IGiKbGenItemObj readGenItemByAltIdx( String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId )
	{
		return( readGenItemByAltIdx( Name,
			ToolSetId,
			ScopeDefId,
			GenDefId,
			false ) );
	}

	@Override
	public IGiKbGenItemObj readGenItemByAltIdx( String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId, boolean forceRead )
	{
		if( indexByAltIdx == null ) {
			indexByAltIdx = new HashMap< IGiKbGenItemByAltIdxKey,
				IGiKbGenItemObj >();
		}
		IGiKbGenItemByAltIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByAltIdxKey();
		key.setRequiredName( Name );
		key.setRequiredToolSetId( ToolSetId );
		key.setOptionalScopeDefId( ScopeDefId );
		key.setRequiredGenDefId( GenDefId );
		IGiKbGenItemObj obj = null;
		if( ( ! forceRead ) && indexByAltIdx.containsKey( key ) ) {
			obj = indexByAltIdx.get( key );
		}
		else {
			IGiKbGenItem rec = schema.getGiKbBackingStore().getTableGenItem().readDerivedByAltIdx( null,
				Name,
				ToolSetId,
				ScopeDefId,
				GenDefId );
			if( rec != null ) {
				obj = (IGiKbGenItemObj)schema.getGenItemTableObj().constructByClassCode( rec.getClassCode() );
				obj.setRec( rec );
				obj.setPKey( rec.getPKey() );
				obj = (IGiKbGenItemObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public List<IGiKbGenItemObj> readGenItemByGelExecIdx( Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId )
	{
		return( readGenItemByGelExecIdx( GelExecutableTenantId,
			GelExecutableGelCacheId,
			GelExecutableId,
			false ) );
	}

	@Override
	public List<IGiKbGenItemObj> readGenItemByGelExecIdx( Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId,
		boolean forceRead )
	{
		final String S_ProcName = "readGenItemByGelExecIdx";
		IGiKbGenItemByGelExecIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByGelExecIdxKey();
		key.setOptionalGelExecutableTenantId( GelExecutableTenantId );
		key.setOptionalGelExecutableGelCacheId( GelExecutableGelCacheId );
		key.setOptionalGelExecutableId( GelExecutableId );
		Map<IGiKbGenItemPKey, IGiKbGenItemObj> dict;
		if( indexByGelExecIdx == null ) {
			indexByGelExecIdx = new HashMap< IGiKbGenItemByGelExecIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenItemObj > >();
		}
		if( ( ! forceRead ) && indexByGelExecIdx.containsKey( key ) ) {
			dict = indexByGelExecIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGenItemPKey, IGiKbGenItemObj>();
			IGiKbGenItemObj obj;
			IGiKbGenItem[] recList = schema.getGiKbBackingStore().getTableGenItem().readDerivedByGelExecIdx( null,
				GelExecutableTenantId,
				GelExecutableGelCacheId,
				GelExecutableId );
			IGiKbGenItem rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGenItemObj)schema.getGenItemTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGenItemObj realised = (IGiKbGenItemObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByGelExecIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGenItemObj arr[] = new IGiKbGenItemObj[len];
		Iterator<IGiKbGenItemObj> valIter = dict.values().iterator();
		int idx = 0;
		while( ( idx < len ) && valIter.hasNext() ) {
			arr[idx++] = valIter.next();
		}
		if( idx < len ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"idx",
				idx,
				len );
		}
		else if( valIter.hasNext() ) {
			throw new CFArgumentOverflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
		}
		ArrayList<IGiKbGenItemObj> arrayList = new ArrayList<IGiKbGenItemObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGenItemObj> cmp = new Comparator<IGiKbGenItemObj>() {
			@Override
			public int compare( IGiKbGenItemObj lhs, IGiKbGenItemObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					IGiKbGenItemPKey lhsPKey = lhs.getPKey();
					IGiKbGenItemPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbGenItemObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGenItemObj> readGenItemByProbeIdx( Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId )
	{
		return( readGenItemByProbeIdx( ProbeTenantId,
			ProbeCartridgeId,
			ProbeGenItemId,
			false ) );
	}

	@Override
	public List<IGiKbGenItemObj> readGenItemByProbeIdx( Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId,
		boolean forceRead )
	{
		final String S_ProcName = "readGenItemByProbeIdx";
		IGiKbGenItemByProbeIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByProbeIdxKey();
		key.setOptionalProbeTenantId( ProbeTenantId );
		key.setOptionalProbeCartridgeId( ProbeCartridgeId );
		key.setOptionalProbeGenItemId( ProbeGenItemId );
		Map<IGiKbGenItemPKey, IGiKbGenItemObj> dict;
		if( indexByProbeIdx == null ) {
			indexByProbeIdx = new HashMap< IGiKbGenItemByProbeIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenItemObj > >();
		}
		if( ( ! forceRead ) && indexByProbeIdx.containsKey( key ) ) {
			dict = indexByProbeIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGenItemPKey, IGiKbGenItemObj>();
			IGiKbGenItemObj obj;
			IGiKbGenItem[] recList = schema.getGiKbBackingStore().getTableGenItem().readDerivedByProbeIdx( null,
				ProbeTenantId,
				ProbeCartridgeId,
				ProbeGenItemId );
			IGiKbGenItem rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGenItemObj)schema.getGenItemTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGenItemObj realised = (IGiKbGenItemObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByProbeIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGenItemObj arr[] = new IGiKbGenItemObj[len];
		Iterator<IGiKbGenItemObj> valIter = dict.values().iterator();
		int idx = 0;
		while( ( idx < len ) && valIter.hasNext() ) {
			arr[idx++] = valIter.next();
		}
		if( idx < len ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"idx",
				idx,
				len );
		}
		else if( valIter.hasNext() ) {
			throw new CFArgumentOverflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
		}
		ArrayList<IGiKbGenItemObj> arrayList = new ArrayList<IGiKbGenItemObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGenItemObj> cmp = new Comparator<IGiKbGenItemObj>() {
			@Override
			public int compare( IGiKbGenItemObj lhs, IGiKbGenItemObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					IGiKbGenItemPKey lhsPKey = lhs.getPKey();
					IGiKbGenItemPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbGenItemObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public IGiKbGenItemObj readCachedGenItemByItemIdIdx( long TenantId,
		long CartridgeId,
		long ItemId )
	{
		IGiKbGenItemObj obj = null;
		IGiKbGenItemPKey pkey = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newPKey();
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredCartridgeId( CartridgeId );
		pkey.setRequiredItemId( ItemId );
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredCartridgeId( CartridgeId );
		pkey.setRequiredItemId( ItemId );
		obj = readCachedGenItem( pkey );
		return( obj );
	}

	@Override
	public List<IGiKbGenItemObj> readCachedGenItemByTenantIdx( long TenantId )
	{
		final String S_ProcName = "readCachedGenItemByTenantIdx";
		IGiKbGenItemByTenantIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		ArrayList<IGiKbGenItemObj> arrayList = new ArrayList<IGiKbGenItemObj>();
		if( indexByTenantIdx != null ) {
			Map<IGiKbGenItemPKey, IGiKbGenItemObj> dict;
			if( indexByTenantIdx.containsKey( key ) ) {
				dict = indexByTenantIdx.get( key );
				int len = dict.size();
				IGiKbGenItemObj arr[] = new IGiKbGenItemObj[len];
				Iterator<IGiKbGenItemObj> valIter = dict.values().iterator();
				int idx = 0;
				while( ( idx < len ) && valIter.hasNext() ) {
					arr[idx++] = valIter.next();
				}
				if( idx < len ) {
					throw new CFArgumentUnderflowException( getClass(),
						S_ProcName,
						0,
						"idx",
						idx,
						len );
				}
				else if( valIter.hasNext() ) {
					throw new CFArgumentOverflowException( getClass(),
							S_ProcName,
							0,
							"idx",
							idx,
							len );
				}
				for( idx = 0; idx < len; idx ++ ) {
					arrayList.add( arr[idx] );
				}
			}
		}
		else {
			IGiKbGenItemObj obj;
			Iterator<IGiKbGenItemObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGenItemObj> cmp = new Comparator<IGiKbGenItemObj>() {
			@Override
			public int compare( IGiKbGenItemObj lhs, IGiKbGenItemObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					IGiKbGenItemPKey lhsPKey = lhs.getPKey();
					IGiKbGenItemPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public List<IGiKbGenItemObj> readCachedGenItemByCartIdx( long TenantId,
		long CartridgeId )
	{
		final String S_ProcName = "readCachedGenItemByCartIdx";
		IGiKbGenItemByCartIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByCartIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredCartridgeId( CartridgeId );
		ArrayList<IGiKbGenItemObj> arrayList = new ArrayList<IGiKbGenItemObj>();
		if( indexByCartIdx != null ) {
			Map<IGiKbGenItemPKey, IGiKbGenItemObj> dict;
			if( indexByCartIdx.containsKey( key ) ) {
				dict = indexByCartIdx.get( key );
				int len = dict.size();
				IGiKbGenItemObj arr[] = new IGiKbGenItemObj[len];
				Iterator<IGiKbGenItemObj> valIter = dict.values().iterator();
				int idx = 0;
				while( ( idx < len ) && valIter.hasNext() ) {
					arr[idx++] = valIter.next();
				}
				if( idx < len ) {
					throw new CFArgumentUnderflowException( getClass(),
						S_ProcName,
						0,
						"idx",
						idx,
						len );
				}
				else if( valIter.hasNext() ) {
					throw new CFArgumentOverflowException( getClass(),
							S_ProcName,
							0,
							"idx",
							idx,
							len );
				}
				for( idx = 0; idx < len; idx ++ ) {
					arrayList.add( arr[idx] );
				}
			}
		}
		else {
			IGiKbGenItemObj obj;
			Iterator<IGiKbGenItemObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGenItemObj> cmp = new Comparator<IGiKbGenItemObj>() {
			@Override
			public int compare( IGiKbGenItemObj lhs, IGiKbGenItemObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					IGiKbGenItemPKey lhsPKey = lhs.getPKey();
					IGiKbGenItemPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public List<IGiKbGenItemObj> readCachedGenItemByRuleTypeIdx( short RuleTypeId )
	{
		final String S_ProcName = "readCachedGenItemByRuleTypeIdx";
		IGiKbGenItemByRuleTypeIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByRuleTypeIdxKey();
		key.setRequiredRuleTypeId( RuleTypeId );
		ArrayList<IGiKbGenItemObj> arrayList = new ArrayList<IGiKbGenItemObj>();
		if( indexByRuleTypeIdx != null ) {
			Map<IGiKbGenItemPKey, IGiKbGenItemObj> dict;
			if( indexByRuleTypeIdx.containsKey( key ) ) {
				dict = indexByRuleTypeIdx.get( key );
				int len = dict.size();
				IGiKbGenItemObj arr[] = new IGiKbGenItemObj[len];
				Iterator<IGiKbGenItemObj> valIter = dict.values().iterator();
				int idx = 0;
				while( ( idx < len ) && valIter.hasNext() ) {
					arr[idx++] = valIter.next();
				}
				if( idx < len ) {
					throw new CFArgumentUnderflowException( getClass(),
						S_ProcName,
						0,
						"idx",
						idx,
						len );
				}
				else if( valIter.hasNext() ) {
					throw new CFArgumentOverflowException( getClass(),
							S_ProcName,
							0,
							"idx",
							idx,
							len );
				}
				for( idx = 0; idx < len; idx ++ ) {
					arrayList.add( arr[idx] );
				}
			}
		}
		else {
			IGiKbGenItemObj obj;
			Iterator<IGiKbGenItemObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGenItemObj> cmp = new Comparator<IGiKbGenItemObj>() {
			@Override
			public int compare( IGiKbGenItemObj lhs, IGiKbGenItemObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					IGiKbGenItemPKey lhsPKey = lhs.getPKey();
					IGiKbGenItemPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public List<IGiKbGenItemObj> readCachedGenItemByToolSetIdx( short ToolSetId )
	{
		final String S_ProcName = "readCachedGenItemByToolSetIdx";
		IGiKbGenItemByToolSetIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByToolSetIdxKey();
		key.setRequiredToolSetId( ToolSetId );
		ArrayList<IGiKbGenItemObj> arrayList = new ArrayList<IGiKbGenItemObj>();
		if( indexByToolSetIdx != null ) {
			Map<IGiKbGenItemPKey, IGiKbGenItemObj> dict;
			if( indexByToolSetIdx.containsKey( key ) ) {
				dict = indexByToolSetIdx.get( key );
				int len = dict.size();
				IGiKbGenItemObj arr[] = new IGiKbGenItemObj[len];
				Iterator<IGiKbGenItemObj> valIter = dict.values().iterator();
				int idx = 0;
				while( ( idx < len ) && valIter.hasNext() ) {
					arr[idx++] = valIter.next();
				}
				if( idx < len ) {
					throw new CFArgumentUnderflowException( getClass(),
						S_ProcName,
						0,
						"idx",
						idx,
						len );
				}
				else if( valIter.hasNext() ) {
					throw new CFArgumentOverflowException( getClass(),
							S_ProcName,
							0,
							"idx",
							idx,
							len );
				}
				for( idx = 0; idx < len; idx ++ ) {
					arrayList.add( arr[idx] );
				}
			}
		}
		else {
			IGiKbGenItemObj obj;
			Iterator<IGiKbGenItemObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGenItemObj> cmp = new Comparator<IGiKbGenItemObj>() {
			@Override
			public int compare( IGiKbGenItemObj lhs, IGiKbGenItemObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					IGiKbGenItemPKey lhsPKey = lhs.getPKey();
					IGiKbGenItemPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public List<IGiKbGenItemObj> readCachedGenItemByScopeIdx( Short ScopeDefId )
	{
		final String S_ProcName = "readCachedGenItemByScopeIdx";
		IGiKbGenItemByScopeIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByScopeIdxKey();
		key.setOptionalScopeDefId( ScopeDefId );
		ArrayList<IGiKbGenItemObj> arrayList = new ArrayList<IGiKbGenItemObj>();
		if( indexByScopeIdx != null ) {
			Map<IGiKbGenItemPKey, IGiKbGenItemObj> dict;
			if( indexByScopeIdx.containsKey( key ) ) {
				dict = indexByScopeIdx.get( key );
				int len = dict.size();
				IGiKbGenItemObj arr[] = new IGiKbGenItemObj[len];
				Iterator<IGiKbGenItemObj> valIter = dict.values().iterator();
				int idx = 0;
				while( ( idx < len ) && valIter.hasNext() ) {
					arr[idx++] = valIter.next();
				}
				if( idx < len ) {
					throw new CFArgumentUnderflowException( getClass(),
						S_ProcName,
						0,
						"idx",
						idx,
						len );
				}
				else if( valIter.hasNext() ) {
					throw new CFArgumentOverflowException( getClass(),
							S_ProcName,
							0,
							"idx",
							idx,
							len );
				}
				for( idx = 0; idx < len; idx ++ ) {
					arrayList.add( arr[idx] );
				}
			}
		}
		else {
			IGiKbGenItemObj obj;
			Iterator<IGiKbGenItemObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGenItemObj> cmp = new Comparator<IGiKbGenItemObj>() {
			@Override
			public int compare( IGiKbGenItemObj lhs, IGiKbGenItemObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					IGiKbGenItemPKey lhsPKey = lhs.getPKey();
					IGiKbGenItemPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public List<IGiKbGenItemObj> readCachedGenItemByGenDefIdx( short GenDefId )
	{
		final String S_ProcName = "readCachedGenItemByGenDefIdx";
		IGiKbGenItemByGenDefIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByGenDefIdxKey();
		key.setRequiredGenDefId( GenDefId );
		ArrayList<IGiKbGenItemObj> arrayList = new ArrayList<IGiKbGenItemObj>();
		if( indexByGenDefIdx != null ) {
			Map<IGiKbGenItemPKey, IGiKbGenItemObj> dict;
			if( indexByGenDefIdx.containsKey( key ) ) {
				dict = indexByGenDefIdx.get( key );
				int len = dict.size();
				IGiKbGenItemObj arr[] = new IGiKbGenItemObj[len];
				Iterator<IGiKbGenItemObj> valIter = dict.values().iterator();
				int idx = 0;
				while( ( idx < len ) && valIter.hasNext() ) {
					arr[idx++] = valIter.next();
				}
				if( idx < len ) {
					throw new CFArgumentUnderflowException( getClass(),
						S_ProcName,
						0,
						"idx",
						idx,
						len );
				}
				else if( valIter.hasNext() ) {
					throw new CFArgumentOverflowException( getClass(),
							S_ProcName,
							0,
							"idx",
							idx,
							len );
				}
				for( idx = 0; idx < len; idx ++ ) {
					arrayList.add( arr[idx] );
				}
			}
		}
		else {
			IGiKbGenItemObj obj;
			Iterator<IGiKbGenItemObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGenItemObj> cmp = new Comparator<IGiKbGenItemObj>() {
			@Override
			public int compare( IGiKbGenItemObj lhs, IGiKbGenItemObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					IGiKbGenItemPKey lhsPKey = lhs.getPKey();
					IGiKbGenItemPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public IGiKbGenItemObj readCachedGenItemByAltIdx( String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId )
	{
		IGiKbGenItemObj obj = null;
		IGiKbGenItemByAltIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByAltIdxKey();
		key.setRequiredName( Name );
		key.setRequiredToolSetId( ToolSetId );
		key.setOptionalScopeDefId( ScopeDefId );
		key.setRequiredGenDefId( GenDefId );
		if( indexByAltIdx != null ) {
			if( indexByAltIdx.containsKey( key ) ) {
				obj = indexByAltIdx.get( key );
			}
			else {
				Iterator<IGiKbGenItemObj> valIter = members.values().iterator();
				while( ( obj == null ) && valIter.hasNext() ) {
					obj = valIter.next();
					if( obj != null ) {
						if( obj.getRec().compareTo( key ) != 0 ) {
							obj = null;
						}
					}
				}
			}
		}
		else {
			Iterator<IGiKbGenItemObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) != 0 ) {
						obj = null;
					}
				}
			}
		}
		return( obj );
	}

	@Override
	public List<IGiKbGenItemObj> readCachedGenItemByGelExecIdx( Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId )
	{
		final String S_ProcName = "readCachedGenItemByGelExecIdx";
		IGiKbGenItemByGelExecIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByGelExecIdxKey();
		key.setOptionalGelExecutableTenantId( GelExecutableTenantId );
		key.setOptionalGelExecutableGelCacheId( GelExecutableGelCacheId );
		key.setOptionalGelExecutableId( GelExecutableId );
		ArrayList<IGiKbGenItemObj> arrayList = new ArrayList<IGiKbGenItemObj>();
		if( indexByGelExecIdx != null ) {
			Map<IGiKbGenItemPKey, IGiKbGenItemObj> dict;
			if( indexByGelExecIdx.containsKey( key ) ) {
				dict = indexByGelExecIdx.get( key );
				int len = dict.size();
				IGiKbGenItemObj arr[] = new IGiKbGenItemObj[len];
				Iterator<IGiKbGenItemObj> valIter = dict.values().iterator();
				int idx = 0;
				while( ( idx < len ) && valIter.hasNext() ) {
					arr[idx++] = valIter.next();
				}
				if( idx < len ) {
					throw new CFArgumentUnderflowException( getClass(),
						S_ProcName,
						0,
						"idx",
						idx,
						len );
				}
				else if( valIter.hasNext() ) {
					throw new CFArgumentOverflowException( getClass(),
							S_ProcName,
							0,
							"idx",
							idx,
							len );
				}
				for( idx = 0; idx < len; idx ++ ) {
					arrayList.add( arr[idx] );
				}
			}
		}
		else {
			IGiKbGenItemObj obj;
			Iterator<IGiKbGenItemObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGenItemObj> cmp = new Comparator<IGiKbGenItemObj>() {
			@Override
			public int compare( IGiKbGenItemObj lhs, IGiKbGenItemObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					IGiKbGenItemPKey lhsPKey = lhs.getPKey();
					IGiKbGenItemPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public List<IGiKbGenItemObj> readCachedGenItemByProbeIdx( Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId )
	{
		final String S_ProcName = "readCachedGenItemByProbeIdx";
		IGiKbGenItemByProbeIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByProbeIdxKey();
		key.setOptionalProbeTenantId( ProbeTenantId );
		key.setOptionalProbeCartridgeId( ProbeCartridgeId );
		key.setOptionalProbeGenItemId( ProbeGenItemId );
		ArrayList<IGiKbGenItemObj> arrayList = new ArrayList<IGiKbGenItemObj>();
		if( indexByProbeIdx != null ) {
			Map<IGiKbGenItemPKey, IGiKbGenItemObj> dict;
			if( indexByProbeIdx.containsKey( key ) ) {
				dict = indexByProbeIdx.get( key );
				int len = dict.size();
				IGiKbGenItemObj arr[] = new IGiKbGenItemObj[len];
				Iterator<IGiKbGenItemObj> valIter = dict.values().iterator();
				int idx = 0;
				while( ( idx < len ) && valIter.hasNext() ) {
					arr[idx++] = valIter.next();
				}
				if( idx < len ) {
					throw new CFArgumentUnderflowException( getClass(),
						S_ProcName,
						0,
						"idx",
						idx,
						len );
				}
				else if( valIter.hasNext() ) {
					throw new CFArgumentOverflowException( getClass(),
							S_ProcName,
							0,
							"idx",
							idx,
							len );
				}
				for( idx = 0; idx < len; idx ++ ) {
					arrayList.add( arr[idx] );
				}
			}
		}
		else {
			IGiKbGenItemObj obj;
			Iterator<IGiKbGenItemObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGenItemObj> cmp = new Comparator<IGiKbGenItemObj>() {
			@Override
			public int compare( IGiKbGenItemObj lhs, IGiKbGenItemObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					IGiKbGenItemPKey lhsPKey = lhs.getPKey();
					IGiKbGenItemPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public void deepDisposeGenItemByItemIdIdx( long TenantId,
		long CartridgeId,
		long ItemId )
	{
		IGiKbGenItemObj obj = readCachedGenItemByItemIdIdx( TenantId,
				CartridgeId,
				ItemId );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public void deepDisposeGenItemByTenantIdx( long TenantId )
	{
		final String S_ProcName = "deepDisposeGenItemByTenantIdx";
		IGiKbGenItemObj obj;
		List<IGiKbGenItemObj> arrayList = readCachedGenItemByTenantIdx( TenantId );
		if( arrayList != null )  {
			Iterator<IGiKbGenItemObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGenItemByCartIdx( long TenantId,
		long CartridgeId )
	{
		final String S_ProcName = "deepDisposeGenItemByCartIdx";
		IGiKbGenItemObj obj;
		List<IGiKbGenItemObj> arrayList = readCachedGenItemByCartIdx( TenantId,
				CartridgeId );
		if( arrayList != null )  {
			Iterator<IGiKbGenItemObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGenItemByRuleTypeIdx( short RuleTypeId )
	{
		final String S_ProcName = "deepDisposeGenItemByRuleTypeIdx";
		IGiKbGenItemObj obj;
		List<IGiKbGenItemObj> arrayList = readCachedGenItemByRuleTypeIdx( RuleTypeId );
		if( arrayList != null )  {
			Iterator<IGiKbGenItemObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGenItemByToolSetIdx( short ToolSetId )
	{
		final String S_ProcName = "deepDisposeGenItemByToolSetIdx";
		IGiKbGenItemObj obj;
		List<IGiKbGenItemObj> arrayList = readCachedGenItemByToolSetIdx( ToolSetId );
		if( arrayList != null )  {
			Iterator<IGiKbGenItemObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGenItemByScopeIdx( Short ScopeDefId )
	{
		final String S_ProcName = "deepDisposeGenItemByScopeIdx";
		IGiKbGenItemObj obj;
		List<IGiKbGenItemObj> arrayList = readCachedGenItemByScopeIdx( ScopeDefId );
		if( arrayList != null )  {
			Iterator<IGiKbGenItemObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGenItemByGenDefIdx( short GenDefId )
	{
		final String S_ProcName = "deepDisposeGenItemByGenDefIdx";
		IGiKbGenItemObj obj;
		List<IGiKbGenItemObj> arrayList = readCachedGenItemByGenDefIdx( GenDefId );
		if( arrayList != null )  {
			Iterator<IGiKbGenItemObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGenItemByAltIdx( String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId )
	{
		IGiKbGenItemObj obj = readCachedGenItemByAltIdx( Name,
				ToolSetId,
				ScopeDefId,
				GenDefId );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public void deepDisposeGenItemByGelExecIdx( Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId )
	{
		final String S_ProcName = "deepDisposeGenItemByGelExecIdx";
		IGiKbGenItemObj obj;
		List<IGiKbGenItemObj> arrayList = readCachedGenItemByGelExecIdx( GelExecutableTenantId,
				GelExecutableGelCacheId,
				GelExecutableId );
		if( arrayList != null )  {
			Iterator<IGiKbGenItemObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGenItemByProbeIdx( Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId )
	{
		final String S_ProcName = "deepDisposeGenItemByProbeIdx";
		IGiKbGenItemObj obj;
		List<IGiKbGenItemObj> arrayList = readCachedGenItemByProbeIdx( ProbeTenantId,
				ProbeCartridgeId,
				ProbeGenItemId );
		if( arrayList != null )  {
			Iterator<IGiKbGenItemObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public IGiKbGenItemObj updateGenItem( IGiKbGenItemObj Obj ) {
		IGiKbGenItemObj obj = Obj;
		schema.getGiKbBackingStore().getTableGenItem().updateGenItem( null,
			Obj.getGenItemRec() );
		if( Obj.getClassCode() == ((IGiKbSchemaObj)getSchema()).getGenItemTableObj().getClassCode() ) {
			obj = (IGiKbGenItemObj)Obj.realise();
		}
		obj.endEdit();
		return( obj );
	}

	@Override
	public void deleteGenItem( IGiKbGenItemObj Obj ) {
		IGiKbGenItemObj obj = Obj;
		schema.getGiKbBackingStore().getTableGenItem().deleteGenItem( null,
			obj.getGenItemRec() );
		Obj.forget();
	}

	@Override
	public void deleteGenItemByItemIdIdx( long TenantId,
		long CartridgeId,
		long ItemId )
	{
		IGiKbGenItemObj obj = readGenItem(TenantId,
				CartridgeId,
				ItemId);
		if( obj != null ) {
			IGiKbGenItemEditObj editObj = (IGiKbGenItemEditObj)obj.getEdit();
			boolean editStarted;
			if( editObj == null ) {
				editObj = (IGiKbGenItemEditObj)obj.beginEdit();
				if( editObj != null ) {
					editStarted = true;
				}
				else {
					editStarted = false;
				}
			}
			else {
				editStarted = false;
			}
			if( editObj != null ) {
				editObj.deleteInstance();
				if( editStarted ) {
					editObj.endEdit();
				}
			}
			obj.forget();
		}
		deepDisposeGenItemByItemIdIdx( TenantId,
				CartridgeId,
				ItemId );
	}

	@Override
	public void deleteGenItemByTenantIdx( long TenantId )
	{
		IGiKbGenItemByTenantIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		if( indexByTenantIdx == null ) {
			indexByTenantIdx = new HashMap< IGiKbGenItemByTenantIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenItemObj > >();
		}
		if( indexByTenantIdx.containsKey( key ) ) {
			Map<IGiKbGenItemPKey, IGiKbGenItemObj> dict = indexByTenantIdx.get( key );
			schema.getGiKbBackingStore().getTableGenItem().deleteGenItemByTenantIdx( null,
				TenantId );
			Iterator<IGiKbGenItemObj> iter = dict.values().iterator();
			IGiKbGenItemObj obj;
			List<IGiKbGenItemObj> toForget = new LinkedList<IGiKbGenItemObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByTenantIdx.remove( key );
		}
		else {
			schema.getGiKbBackingStore().getTableGenItem().deleteGenItemByTenantIdx( null,
				TenantId );
		}
		deepDisposeGenItemByTenantIdx( TenantId );
	}

	@Override
	public void deleteGenItemByCartIdx( long TenantId,
		long CartridgeId )
	{
		IGiKbGenItemByCartIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByCartIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredCartridgeId( CartridgeId );
		if( indexByCartIdx == null ) {
			indexByCartIdx = new HashMap< IGiKbGenItemByCartIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenItemObj > >();
		}
		if( indexByCartIdx.containsKey( key ) ) {
			Map<IGiKbGenItemPKey, IGiKbGenItemObj> dict = indexByCartIdx.get( key );
			schema.getGiKbBackingStore().getTableGenItem().deleteGenItemByCartIdx( null,
				TenantId,
				CartridgeId );
			Iterator<IGiKbGenItemObj> iter = dict.values().iterator();
			IGiKbGenItemObj obj;
			List<IGiKbGenItemObj> toForget = new LinkedList<IGiKbGenItemObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByCartIdx.remove( key );
		}
		else {
			schema.getGiKbBackingStore().getTableGenItem().deleteGenItemByCartIdx( null,
				TenantId,
				CartridgeId );
		}
		deepDisposeGenItemByCartIdx( TenantId,
				CartridgeId );
	}

	@Override
	public void deleteGenItemByRuleTypeIdx( short RuleTypeId )
	{
		IGiKbGenItemByRuleTypeIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByRuleTypeIdxKey();
		key.setRequiredRuleTypeId( RuleTypeId );
		if( indexByRuleTypeIdx == null ) {
			indexByRuleTypeIdx = new HashMap< IGiKbGenItemByRuleTypeIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenItemObj > >();
		}
		if( indexByRuleTypeIdx.containsKey( key ) ) {
			Map<IGiKbGenItemPKey, IGiKbGenItemObj> dict = indexByRuleTypeIdx.get( key );
			schema.getGiKbBackingStore().getTableGenItem().deleteGenItemByRuleTypeIdx( null,
				RuleTypeId );
			Iterator<IGiKbGenItemObj> iter = dict.values().iterator();
			IGiKbGenItemObj obj;
			List<IGiKbGenItemObj> toForget = new LinkedList<IGiKbGenItemObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByRuleTypeIdx.remove( key );
		}
		else {
			schema.getGiKbBackingStore().getTableGenItem().deleteGenItemByRuleTypeIdx( null,
				RuleTypeId );
		}
		deepDisposeGenItemByRuleTypeIdx( RuleTypeId );
	}

	@Override
	public void deleteGenItemByToolSetIdx( short ToolSetId )
	{
		IGiKbGenItemByToolSetIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByToolSetIdxKey();
		key.setRequiredToolSetId( ToolSetId );
		if( indexByToolSetIdx == null ) {
			indexByToolSetIdx = new HashMap< IGiKbGenItemByToolSetIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenItemObj > >();
		}
		if( indexByToolSetIdx.containsKey( key ) ) {
			Map<IGiKbGenItemPKey, IGiKbGenItemObj> dict = indexByToolSetIdx.get( key );
			schema.getGiKbBackingStore().getTableGenItem().deleteGenItemByToolSetIdx( null,
				ToolSetId );
			Iterator<IGiKbGenItemObj> iter = dict.values().iterator();
			IGiKbGenItemObj obj;
			List<IGiKbGenItemObj> toForget = new LinkedList<IGiKbGenItemObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByToolSetIdx.remove( key );
		}
		else {
			schema.getGiKbBackingStore().getTableGenItem().deleteGenItemByToolSetIdx( null,
				ToolSetId );
		}
		deepDisposeGenItemByToolSetIdx( ToolSetId );
	}

	@Override
	public void deleteGenItemByScopeIdx( Short ScopeDefId )
	{
		IGiKbGenItemByScopeIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByScopeIdxKey();
		key.setOptionalScopeDefId( ScopeDefId );
		if( indexByScopeIdx == null ) {
			indexByScopeIdx = new HashMap< IGiKbGenItemByScopeIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenItemObj > >();
		}
		if( indexByScopeIdx.containsKey( key ) ) {
			Map<IGiKbGenItemPKey, IGiKbGenItemObj> dict = indexByScopeIdx.get( key );
			schema.getGiKbBackingStore().getTableGenItem().deleteGenItemByScopeIdx( null,
				ScopeDefId );
			Iterator<IGiKbGenItemObj> iter = dict.values().iterator();
			IGiKbGenItemObj obj;
			List<IGiKbGenItemObj> toForget = new LinkedList<IGiKbGenItemObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByScopeIdx.remove( key );
		}
		else {
			schema.getGiKbBackingStore().getTableGenItem().deleteGenItemByScopeIdx( null,
				ScopeDefId );
		}
		deepDisposeGenItemByScopeIdx( ScopeDefId );
	}

	@Override
	public void deleteGenItemByGenDefIdx( short GenDefId )
	{
		IGiKbGenItemByGenDefIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByGenDefIdxKey();
		key.setRequiredGenDefId( GenDefId );
		if( indexByGenDefIdx == null ) {
			indexByGenDefIdx = new HashMap< IGiKbGenItemByGenDefIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenItemObj > >();
		}
		if( indexByGenDefIdx.containsKey( key ) ) {
			Map<IGiKbGenItemPKey, IGiKbGenItemObj> dict = indexByGenDefIdx.get( key );
			schema.getGiKbBackingStore().getTableGenItem().deleteGenItemByGenDefIdx( null,
				GenDefId );
			Iterator<IGiKbGenItemObj> iter = dict.values().iterator();
			IGiKbGenItemObj obj;
			List<IGiKbGenItemObj> toForget = new LinkedList<IGiKbGenItemObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByGenDefIdx.remove( key );
		}
		else {
			schema.getGiKbBackingStore().getTableGenItem().deleteGenItemByGenDefIdx( null,
				GenDefId );
		}
		deepDisposeGenItemByGenDefIdx( GenDefId );
	}

	@Override
	public void deleteGenItemByAltIdx( String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId )
	{
		if( indexByAltIdx == null ) {
			indexByAltIdx = new HashMap< IGiKbGenItemByAltIdxKey,
				IGiKbGenItemObj >();
		}
		IGiKbGenItemByAltIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByAltIdxKey();
		key.setRequiredName( Name );
		key.setRequiredToolSetId( ToolSetId );
		key.setOptionalScopeDefId( ScopeDefId );
		key.setRequiredGenDefId( GenDefId );
		IGiKbGenItemObj obj = null;
		if( indexByAltIdx.containsKey( key ) ) {
			obj = indexByAltIdx.get( key );
			schema.getGiKbBackingStore().getTableGenItem().deleteGenItemByAltIdx( null,
				Name,
				ToolSetId,
				ScopeDefId,
				GenDefId );
			obj.forget();
		}
		else {
			schema.getGiKbBackingStore().getTableGenItem().deleteGenItemByAltIdx( null,
				Name,
				ToolSetId,
				ScopeDefId,
				GenDefId );
		}
		deepDisposeGenItemByAltIdx( Name,
				ToolSetId,
				ScopeDefId,
				GenDefId );
	}

	@Override
	public void deleteGenItemByGelExecIdx( Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId )
	{
		IGiKbGenItemByGelExecIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByGelExecIdxKey();
		key.setOptionalGelExecutableTenantId( GelExecutableTenantId );
		key.setOptionalGelExecutableGelCacheId( GelExecutableGelCacheId );
		key.setOptionalGelExecutableId( GelExecutableId );
		if( indexByGelExecIdx == null ) {
			indexByGelExecIdx = new HashMap< IGiKbGenItemByGelExecIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenItemObj > >();
		}
		if( indexByGelExecIdx.containsKey( key ) ) {
			Map<IGiKbGenItemPKey, IGiKbGenItemObj> dict = indexByGelExecIdx.get( key );
			schema.getGiKbBackingStore().getTableGenItem().deleteGenItemByGelExecIdx( null,
				GelExecutableTenantId,
				GelExecutableGelCacheId,
				GelExecutableId );
			Iterator<IGiKbGenItemObj> iter = dict.values().iterator();
			IGiKbGenItemObj obj;
			List<IGiKbGenItemObj> toForget = new LinkedList<IGiKbGenItemObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByGelExecIdx.remove( key );
		}
		else {
			schema.getGiKbBackingStore().getTableGenItem().deleteGenItemByGelExecIdx( null,
				GelExecutableTenantId,
				GelExecutableGelCacheId,
				GelExecutableId );
		}
		deepDisposeGenItemByGelExecIdx( GelExecutableTenantId,
				GelExecutableGelCacheId,
				GelExecutableId );
	}

	@Override
	public void deleteGenItemByProbeIdx( Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId )
	{
		IGiKbGenItemByProbeIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByProbeIdxKey();
		key.setOptionalProbeTenantId( ProbeTenantId );
		key.setOptionalProbeCartridgeId( ProbeCartridgeId );
		key.setOptionalProbeGenItemId( ProbeGenItemId );
		if( indexByProbeIdx == null ) {
			indexByProbeIdx = new HashMap< IGiKbGenItemByProbeIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenItemObj > >();
		}
		if( indexByProbeIdx.containsKey( key ) ) {
			Map<IGiKbGenItemPKey, IGiKbGenItemObj> dict = indexByProbeIdx.get( key );
			schema.getGiKbBackingStore().getTableGenItem().deleteGenItemByProbeIdx( null,
				ProbeTenantId,
				ProbeCartridgeId,
				ProbeGenItemId );
			Iterator<IGiKbGenItemObj> iter = dict.values().iterator();
			IGiKbGenItemObj obj;
			List<IGiKbGenItemObj> toForget = new LinkedList<IGiKbGenItemObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByProbeIdx.remove( key );
		}
		else {
			schema.getGiKbBackingStore().getTableGenItem().deleteGenItemByProbeIdx( null,
				ProbeTenantId,
				ProbeCartridgeId,
				ProbeGenItemId );
		}
		deepDisposeGenItemByProbeIdx( ProbeTenantId,
				ProbeCartridgeId,
				ProbeGenItemId );
	}
}
